import controller.Controller;
import exceptions.MyException;
import model.ProgramState;
import model.adt.*;
import model.expression.*;
import model.statement.*;
import model.type.*;
import model.value.BoolValue;
import model.value.IValue;
import model.value.IntValue;
import model.value.StringValue;
import repository.IRepository;
import repository.Repository;
import view.ExitCommand;
import view.RunExample;
import view.SetFlagCommand;
import view.TextMenu;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Interpreter {
    private static IStmt createExample1() {
        // int v; v=2; Print(v)
        return new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExp(new IntValue(2))),
                        new PrintStmt(new VariableExp("v"))
                )
        );
    }

    private static IStmt createExample2() {
        // int a; int b; a=2+3*5; b=a+1; Print(b)
        // Uses ArithmExpression with char operators, matching your uploaded files
        return new CompStmt(
                new VarDeclStmt("a", new IntType()),
                new CompStmt(
                        new VarDeclStmt("b", new IntType()),
                        new CompStmt(
                                new AssignStmt(
                                        "a",
                                        new ArithmExpression(
                                                new ValueExp(new IntValue(2)),
                                                new ArithmExpression(
                                                        new ValueExp(new IntValue(3)),
                                                        new ValueExp(new IntValue(5)),
                                                        '*' // char op
                                                ),
                                                '+' // char op
                                        )
                                ),
                                new CompStmt(
                                        new AssignStmt(
                                                "b",
                                                new ArithmExpression(
                                                        new VariableExp("a"),
                                                        new ValueExp(new IntValue(1)),
                                                        '+' // char op
                                                )
                                        ),
                                        new PrintStmt(new VariableExp("b"))
                                )
                        )
                )
        );
    }

    private static IStmt createExample3() {
        // bool a; int v; a=true; (If a Then v=2 Else v=3); Print(v)
        return new CompStmt(
                new VarDeclStmt("a", new BoolType()),
                new CompStmt(
                        new VarDeclStmt("v", new IntType()),
                        new CompStmt(
                                new AssignStmt("a", new ValueExp(new BoolValue(true))),
                                new CompStmt(
                                        new IfStmt(
                                                new VariableExp("a"),
                                                new AssignStmt("v", new ValueExp(new IntValue(2))),
                                                new AssignStmt("v", new ValueExp(new IntValue(3)))
                                        ),
                                        new PrintStmt(new VariableExp("v"))
                                )
                        )
                )
        );
    }

    private static IStmt createExample4() {
        // string varf; varf = "test.in"; openRFile(varf); int varc; readFile(varf, varc);
        // Print(varc); readFile(varf, varc); Print(varc); closeRFile(varf);
        return new CompStmt(
                new VarDeclStmt("varf", new StringType()), // Requires StringType
                new CompStmt(
                        new AssignStmt("varf", new ValueExp(new StringValue("test.in"))), // Requires StringValue
                        new CompStmt(
                                new OpenRFile(new VariableExp("varf")), // Requires OpenRFile
                                new CompStmt(
                                        new VarDeclStmt("varc", new IntType()),
                                        new CompStmt(
                                                new ReadFile(new VariableExp("varf"), "varc"), // Requires ReadFile
                                                new CompStmt(
                                                        new PrintStmt(new VariableExp("varc")),
                                                        new CompStmt(
                                                                new ReadFile(new VariableExp("varf"), "varc"),
                                                                new CompStmt(
                                                                        new PrintStmt(new VariableExp("varc")),
                                                                        new CloseRFile(new VariableExp("varf")) // Requires CloseRFile
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
    }

    private static IStmt createExample5() {
        // Ref int v; new(v,20); Ref Ref int a; new(a,v); new(v,30); print(rH(rH(a)))
        // This tests the Safe Garbage Collector
        return new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExp(new IntValue(20))),
                        new CompStmt(
                                new VarDeclStmt("a", new RefType(new RefType(new IntType()))),
                                new CompStmt(
                                        new NewStmt("a", new VariableExp("v")),
                                        new CompStmt(
                                                new NewStmt("v", new ValueExp(new IntValue(30))),
                                                new PrintStmt(
                                                        new ReadHeapExp(new ReadHeapExp(new VariableExp("a")))
                                                ))
                                )
                        )
                )
        );
    }

    private static IStmt createExample6() {
        // int v; v=4; (while (v>0) print(v);v=v-1); print(v)
        // This tests the While Statement
        return new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExp(new IntValue(4))),
                        new CompStmt(
                                new WhileStmt(
                                        new RelExp(new VariableExp("v"), new ValueExp(new IntValue(0)), ">"),
                                        new CompStmt(
                                                new PrintStmt(new VariableExp("v")),
                                                new AssignStmt("v", new ArithmExpression(
                                                        new VariableExp("v"), new ValueExp(new IntValue(1)), '-'))
                                        )
                                ),
                                new PrintStmt(new VariableExp("v"))
                        )
                )
        );
    }

    private static IStmt createExample7() {
        // THIS SHOULD FAIL TYPE CHECKING
        // int v; v="true" (Type Mismatch)
        return new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new AssignStmt("v", new ValueExp(new StringValue("true")))
        );
    }

    private static ProgramState createPrgState(IStmt originalProgram) {
        IStack<IStmt> exeStack = new MyStack<>();
        IDict<String, IValue> symTable = new MyDict<>();
        IList<IValue> output = new MyList<>();
        IDict<StringValue, BufferedReader> fileTable = new MyDict<>();
        IHeap heap = new MyHeap(); // NEW: Heap initialization

        return new ProgramState(exeStack, symTable, output, originalProgram, fileTable, heap);
    }

    private static Controller createController(IStmt stmt, String logFilePath) {
        // NEW: Requirement 5 from Lab 10 - TYPE CHECKING
        try {
            IDict<String, IType> typeEnv = new MyDict<>();
            stmt.typecheck(typeEnv);
        } catch (MyException e) {
            System.out.println("Type Check Error for " + logFilePath + ": " + e.getMessage());
            return null; // Don't create controller if type check fails
        }

        // clear the log file each time we start
        try (PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, false)))) {
            logFile.print("");
        } catch (IOException e) {
            System.err.println("Failed to clear log file: " + logFilePath + " (" + e.getMessage() + ")");
        }

        ProgramState prgState = createPrgState(stmt);
        // pass the log file path to the repo
        IRepository repo = new Repository(prgState, logFilePath);
        return new Controller(repo);
    }

    // --- MAIN METHOD ---
    public static void main(String[] args) {
        TextMenu menu = new TextMenu();

        // list that holds all controllers so the flag can be set on all of them
        List<Controller> controllers = new ArrayList<>();

        // --- Example 1 ---
        IStmt ex1 = createExample1();
        Controller c1 = createController(ex1, "log1.txt");
        if (c1 != null) { controllers.add(c1); menu.addCommand(new RunExample("1", ex1, c1)); }

        // --- Example 2 ---
        IStmt ex2 = createExample2();
        Controller c2 = createController(ex2, "log2.txt");
        if (c2 != null) { controllers.add(c2); menu.addCommand(new RunExample("2", ex2, c2)); }

        // --- Example 3 ---
        IStmt ex3 = createExample3();
        Controller c3 = createController(ex3, "log3.txt");
        if (c3 != null) { controllers.add(c3); menu.addCommand(new RunExample("3", ex3, c3)); }

        // --- Example 4 (File I/O) ---
        IStmt ex4 = createExample4();
        Controller c4 = createController(ex4, "log4.txt");
        if (c4 != null) { controllers.add(c4); menu.addCommand(new RunExample("4", ex4, c4)); }

        // Example 5 (Heap & Garbage Collector)
        IStmt ex5 = createExample5();
        Controller c5 = createController(ex5, "log5.txt");
        if (c5 != null) { controllers.add(c5); menu.addCommand(new RunExample("5", ex5, c5)); }

        // Example 6 (While Statement)
        IStmt ex6 = createExample6();
        Controller c6 = createController(ex6, "log6.txt");
        if (c6 != null) { controllers.add(c6); menu.addCommand(new RunExample("6", ex6, c6)); }

        // Example 7 (Type Checking Failure)
        IStmt ex7 = createExample7();
        Controller c7 = createController(ex7, "log7.txt");
        if (c7 != null) { // Only add if type check passed
            controllers.add(c7);
            menu.addCommand(new RunExample("7", ex7, c7));
        }

        // --- Add Display Flag Command
        menu.addCommand(new SetFlagCommand("8", "Set step-by-step display", controllers));

        // --- Add Exit Command ---
        menu.addCommand(new ExitCommand("0", "Exit"));

        // show the new menu
        menu.show();
    }
}

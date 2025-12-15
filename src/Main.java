/*
import controller.Controller;
import model.adt.*;
import exceptions.MyException;
import model.expression.*;
import model.ProgramState;
import model.statement.*;
import model.type.*;
import model.value.*;
import repository.IRepository;
import repository.Repository;
import view.View;

public class Main {
    public static void main(String[] args) throws MyException {
        // Ex 1
        IStmt ex1 = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExp(new IntValue(2))),
                        new PrintStmt(new VariableExp("v"))
                )
        );

        // Ex 2
        IStmt ex2 = new CompStmt(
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
                                                        '*'
                                                ),
                                                '+'
                                        )
                                ),
                                new CompStmt(
                                        new AssignStmt(
                                                "b",
                                                new ArithmExpression(
                                                        new VariableExp("a"),
                                                        new ValueExp(new IntValue(1)),
                                                        '+'
                                                )
                                        ),
                                        new PrintStmt(new VariableExp("b"))
                                )
                        )
                )
        );


        // Ex 3
        IStmt ex3 = new CompStmt(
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

        // controllers for each example
        Controller c1 = buildController(ex1);
        Controller c2 = buildController(ex2);
        Controller c3 = buildController(ex3);

        // create and populate the view
        View view = new View();
        view.addExample(1, c1);
        view.addExample(2, c2);
        view.addExample(3, c3);

        // start menu
        view.run();
    }

    private static Controller buildController(IStmt program){
        IStack<IStmt> stack = new MyStack<>();
        IDict<String, IValue> symTable = new MyDict<>();
        IList<IValue> output = new MyList<>();

        ProgramState state = new ProgramState(stack, symTable, output, program);
        IRepository repo = new Repository(state);
        repo.addProgramState(state);
        return new Controller(repo);
    }
}
*/
package model.statement;

import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.adt.IStack;
import model.type.IType;

public class CompStmt implements IStmt {
    private IStmt first;
    private IStmt second;

    public CompStmt(IStmt first, IStmt second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        IStack<IStmt> exeStack = prg.getExecStack();
        exeStack.push(second);
        exeStack.push(first);
        return prg;
    }

    @Override
    public IStmt deepCopy() {
        return new CompStmt(first.deepCopy(), second.deepCopy());
    }

    @Override
    public String toString() {
        return "(" + first.toString() + ";" + second.toString() + ")";
    }

    @Override
    public IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException {
        return second.typecheck(first.typecheck(typeEnv));
    }
}

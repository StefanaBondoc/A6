package model.statement;

import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.type.IType;

public class NoOpStmt implements IStmt {
    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        return prg;
    }

    @Override
    public IStmt deepCopy() {
        return new NoOpStmt();
    }

    @Override
    public String toString() {
        return "NoOp";
    }

    @Override
    public IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException {
        return typeEnv;
    }
}

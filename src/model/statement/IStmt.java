package model.statement;

import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.type.IType;

public interface IStmt {
    ProgramState execute(ProgramState prg) throws MyException;
    IStmt deepCopy();

    IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException;
}

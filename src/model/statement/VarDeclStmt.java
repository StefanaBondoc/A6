package model.statement;

import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.type.IType;
import model.value.IValue;

public class VarDeclStmt implements IStmt {
    private String id;
    private IType type;

    public VarDeclStmt(String id, IType type) {
        this.id = id;
        this.type = type;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        IDict<String, IValue> symTable = prg.getSymTable();
        if (symTable.isDefined(id)) {
            throw new MyException("Variable " + id + " is already declared.");
        }
        symTable.put(id, type.defaultValue());

        return prg;
    }

    @Override
    public IStmt deepCopy() {
        return new VarDeclStmt(this.id, this.type.deepCopy());
    }

    @Override
    public String toString() {
        return type.toString() + " " + id;
    }

    @Override
    public IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException {
        typeEnv.put(id, type);
        return typeEnv;
    }
}

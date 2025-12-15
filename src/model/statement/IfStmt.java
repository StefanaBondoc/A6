package model.statement;

import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.expression.IExp;
import model.type.BoolType;
import model.type.IType;
import model.value.BoolValue;
import model.value.IValue;

public class IfStmt implements IStmt {
    private IExp exp;
    private IStmt thenStmt;
    private IStmt elseStmt;

    public IfStmt(IExp exp, IStmt thenStmt, IStmt elseStmt) {
        this.exp = exp;
        this.thenStmt = thenStmt;
        this.elseStmt = elseStmt;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        IValue val;
        try {
            val = exp.evaluate(prg.getSymTable(), prg.getHeap());
        } catch (MyException e) {
            throw new MyException("IfStmt: " + e.getMessage());
        }
        if (val.getType().equals(new BoolType())) {
            if (((BoolValue) val).getValue()) {
                prg.getExecStack().push(this.thenStmt);
            } else {
                prg.getExecStack().push(this.elseStmt);
            }
        } else {
            throw new MyException("IfStmt: Condition is not of type bool");
        }
        return prg;
    }

    @Override
    public IStmt deepCopy() {
        return new IfStmt(this.exp.deepCopy(), this.thenStmt.deepCopy(), this.elseStmt.deepCopy());
    }

    @Override
    public String toString() {
        return "IF(" + exp.toString() + ") THEN(" + thenStmt.toString() + ") ELSE(" + elseStmt.toString() + ")";
    }

    @Override
    public IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException {
        IType typexp = exp.typecheck(typeEnv);
        if (typexp.equals(new BoolType())) {
            // Use deepCopy() to simulate "clone" for scoping
            thenStmt.typecheck(typeEnv.deepCopy());
            elseStmt.typecheck(typeEnv.deepCopy());
            return typeEnv;
        } else {
            throw new MyException("The condition of IF has not the type bool");
        }
    }
}

package model.statement;

import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.expression.IExp;
import model.type.BoolType;
import model.type.IType;
import model.value.BoolValue;
import model.value.IValue;

public class WhileStmt implements IStmt {
    private IExp expression;
    private IStmt stmt;

    public WhileStmt(IExp expression, IStmt stmt) {
        this.expression = expression;
        this.stmt = stmt;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        IValue value;
        try {
            value = expression.evaluate(prg.getSymTable(), prg.getHeap());
        } catch (MyException e) {
            throw new MyException(e.getMessage());
        }
        if (!value.getType().equals(new BoolType())) {
            throw new MyException("Expression is not of BoolType");
        }
        BoolValue boolValue = (BoolValue) value;
        if (boolValue.getValue()) {
            prg.getExecStack().push(this);
            prg.getExecStack().push(stmt);
        }
        return prg;
    }

    @Override
    public IStmt deepCopy() {
        return new WhileStmt(expression.deepCopy(), stmt.deepCopy());
    }

    @Override
    public String toString() {
        return "WhileStmt(" + expression.toString() + ") { " + stmt.toString() + " }";
    }

    @Override
    public IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException {
        IType typexp = expression.typecheck(typeEnv);
        if (typexp.equals(new BoolType())) {
            stmt.typecheck(typeEnv.deepCopy());
            return typeEnv;
        } else {
            throw new MyException("The condition of WHILE has not the type bool");
        }
    }
}

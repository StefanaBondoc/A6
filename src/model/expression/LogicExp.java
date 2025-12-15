package model.expression;

import exceptions.MyException;
import model.adt.IDict;
import model.adt.IHeap;
import model.type.BoolType;
import model.type.IType;
import model.value.BoolValue;
import model.value.IValue;

public class LogicExp implements IExp {
    private IExp exp1;
    private IExp exp2;
    private String operation;

    public LogicExp(IExp exp1, IExp exp2, String operation) {
        this.exp1 = exp1;
        this.exp2 = exp2;
        this.operation = operation;
    }

    @Override
    public IValue evaluate(IDict<String, IValue> symTable, IHeap<Integer, IValue> heap) throws MyException {
        IValue v1, v2;
        try {
            v1 = exp1.evaluate(symTable, heap);
        } catch (MyException e) {
            throw new MyException("First operand could not be evaluated: " + e.getMessage());
        }
        if (v1.getType().equals(new BoolType())) {
            try {
                v2 = exp2.evaluate(symTable, heap);
            } catch (MyException e) {
                throw new MyException("Second operand could not be evaluated: " + e.getMessage());
            }
            if (v2.getType().equals(new BoolType())) {
                BoolValue b1 = (BoolValue) v1;
                BoolValue b2 = (BoolValue) v2;
                boolean n1, n2;
                n1 = Boolean.parseBoolean(b1.toString());
                n2 = Boolean.parseBoolean(b2.toString());
                if (operation.equals("and")) {
                    return new BoolValue(n1 && n2);
                } else if (operation.equals("or")) {
                    return new BoolValue(n1 || n2);
                } else {
                    throw new MyException("Invalid logical operation: " + operation);
                }
            } else {
                throw new MyException("Second operand is not a boolean");
            }
        } else {
            throw new MyException("First operand is not a boolean");
        }
    }

    @Override
    public IExp deepCopy() {
        return new LogicExp(exp1.deepCopy(), exp2.deepCopy(), operation);
    }

    @Override
    public String toString() {
        return exp1.toString() + " " + operation + " " + exp2.toString();
    }

    @Override
    public IType typecheck(IDict<String, IType> typeEnv) throws MyException {
        IType typ1, typ2;
        typ1 = exp1.typecheck(typeEnv);
        typ2 = exp2.typecheck(typeEnv);

        if (typ1.equals(new BoolType())) {
            if (typ2.equals(new BoolType())) {
                return new BoolType();
            } else {
                throw new MyException("Logic: second operand is not a boolean");
            }
        } else {
            throw new MyException("Logic: first operand is not a boolean");
        }
    }
}

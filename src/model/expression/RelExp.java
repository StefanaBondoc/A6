package model.expression;

import exceptions.MyException;
import model.adt.IDict;
import model.adt.IHeap;
import model.type.BoolType;
import model.type.IType;
import model.type.IntType;
import model.type.StringType;
import model.value.BoolValue;
import model.value.IValue;
import model.value.IntValue;

public class RelExp implements IExp{
    private IExp exp1;
    private IExp exp2;
    private String operation;

    public RelExp(IExp exp1, IExp exp2, String operation){
        this.exp1 = exp1;
        this.exp2 = exp2;
        this.operation = operation;
    }

    @Override
    public IValue evaluate(IDict<String, IValue> symTable, IHeap<Integer, IValue> heap) throws MyException {
        IValue v1 = exp1.evaluate(symTable, heap);
        IValue v2 = exp2.evaluate(symTable, heap);

        if (v1.getType().equals(new IntType()) && v2.getType().equals(new IntType())) {
            IntValue i1 =  (IntValue) v1;
            IntValue i2 =  (IntValue) v2;
            int n1 = i1.getValue();
            int n2 = i2.getValue();
            switch (operation) {
                case "<":
                    return new BoolValue(n1 < n2);
                case "<=":
                    return new BoolValue(n1 <= n2);
                case ">":
                    return new BoolValue(n1 > n2);
                case ">=":
                    return new BoolValue(n1 >= n2);
                case "==":
                    return new BoolValue(n1 == n2);
                case "!=":
                    return new BoolValue(n2 != n1);
                default:
                    throw new MyException("Invalid operation");
            }
        }

        throw new MyException("Operands are not of type int");
    }

    @Override
    public IExp deepCopy() {
        return new  RelExp(exp1.deepCopy(), exp2.deepCopy(), operation);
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

        if (typ1.equals(new IntType())) {
            if (typ2.equals(new IntType())) {
                return new BoolType();
            } else {
                throw new MyException("Relational: second operand is not an integer");
            }
        } else {
            throw new MyException("Relational: first operand is not an integer");
        }
    }
}

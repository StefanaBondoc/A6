package model.expression;

import exceptions.MyException;
import model.adt.IDict;
import model.adt.IHeap;
import model.type.IType;
import model.type.IntType;
import model.value.IValue;
import model.value.IntValue;

public class ArithmExpression implements IExp {
    private IExp exp1;
    private IExp exp2;
    private char operation;

    public ArithmExpression(IExp exp1, IExp exp2, char op) {
        this.exp1 = exp1;
        this.exp2 = exp2;
        this.operation = op;
    }

    @Override
    public IValue evaluate(IDict<String, IValue> symTable, IHeap<Integer, IValue> heap) throws MyException {
        IValue v1, v2;
        v1= exp1.evaluate(symTable, heap);
        if(v1.getType().equals(new IntType())){
            v2= exp2.evaluate(symTable, heap);
            if(v2.getType().equals(new IntType())) {
                IntValue i1 = (IntValue) v1;
                IntValue i2 = (IntValue) v2;
                int n1, n2;
                n1 = i1.getValue();
                n2 = i2.getValue();
                return switch (operation) {
                    case '+' -> new IntValue(n1 + n2);
                    case '-' -> new IntValue(n1 - n2);
                    case '*' -> new IntValue(n1 * n2);
                    case '/' -> {
                        if (n2 == 0)
                            throw new MyException("Division by zero");
                        yield new IntValue(n1 / n2);
                    }
                    default -> throw new MyException("Invalid arithmetic operator");
                };
            } else
                throw new MyException("Operand2 is not an integer");
        } else
            throw new MyException("Operand1 is not an integer");
    }

    @Override
    public IExp deepCopy() {
        return new ArithmExpression(exp1.deepCopy(), exp2.deepCopy(), operation);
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
                return new IntType();
            } else {
                throw new MyException("Arithmetic: second operand is not an integer");
            }
        } else {
            throw new MyException("Arithmetic: first operand is not an integer");
        }
    }
}
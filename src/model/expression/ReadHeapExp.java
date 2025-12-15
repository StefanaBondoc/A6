package model.expression;

import exceptions.MyException;
import model.adt.IDict;
import model.adt.IHeap;
import model.type.IType;
import model.type.RefType;
import model.value.IValue;
import model.value.RefValue;

public class ReadHeapExp implements  IExp {
    private IExp expression;
    public ReadHeapExp(IExp expression) {
        this.expression = expression;
    }

    @Override
    public IValue evaluate(IDict<String, IValue> symTable, IHeap<Integer, IValue> heap) throws MyException {
        IValue value = expression.evaluate(symTable, heap);
        if (!(value instanceof RefValue)) {
            throw new MyException("Expected a RefValue, got " + value);
        }

        RefValue refValue = (RefValue) value;
        Integer address = refValue.getAddress();
        if (!heap.isDefined(address)) {
            throw new MyException("Address " + address + " is not defined in heap");
        }
        try {
            return heap.get(address);
        } catch (MyException e) {
            throw new MyException(e.getMessage());
        }
    }

    @Override
    public IExp deepCopy() {
        return new ReadHeapExp(expression.deepCopy());
    }

    @Override
    public String toString() {
        return "ReadHeapExp(" + expression + ")";
    }

    @Override
    public IType typecheck(IDict<String, IType> typeEnv) throws MyException {
        IType typ = expression.typecheck(typeEnv);
        if (typ instanceof RefType) {
            RefType reft = (RefType) typ;
            return reft.getInner();
        } else {
            throw new MyException("The rH argument is not a Ref Type");
        }
    }
}

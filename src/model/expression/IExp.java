package model.expression;

import exceptions.MyException;
import model.adt.IDict;
import model.adt.IHeap;
import model.type.IType;
import model.value.IValue;

public interface IExp {
    IValue evaluate(IDict<String, IValue> symTable, IHeap<Integer, IValue> heap) throws MyException;
    IExp deepCopy();

    IType typecheck(IDict<String, IType> typeEnv) throws MyException;
}

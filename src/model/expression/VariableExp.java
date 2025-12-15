package model.expression;

import exceptions.DictException;
import exceptions.MyException;
import model.adt.IDict;
import model.adt.IHeap;
import model.type.IType;
import model.value.IValue;

public class VariableExp implements IExp {
    private String id;

    public VariableExp(String id) {
        this.id = id;
    }

    @Override
    public IValue evaluate(IDict<String, IValue> symTable, IHeap<Integer, IValue> heap) throws MyException {
        if (symTable.isDefined(this.id)) {
            try {
                return symTable.get(this.id);
            } catch (DictException e) {
                throw new MyException("Error retrieving variable " + this.id + ": " + e.getMessage());
            }
        } else {
            throw new MyException("Variable " + this.id + " is not defined.");
        }
    }

    @Override
    public IExp deepCopy() {
        return new VariableExp(this.id);
    }

    @Override
    public String toString() {
        return this.id;
    }

    @Override
    public IType typecheck(IDict<String, IType> typeEnv) throws MyException {
        try {
            return typeEnv.get(id);
        } catch (DictException e) {
            throw new MyException("Variable " + id + " not defined");
        }
    }
}

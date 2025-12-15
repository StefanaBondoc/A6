package model.type;

import model.value.IValue;
import model.value.IntValue;

public class IntType implements IType {
    String type = "Int";

    @Override
    public boolean equals(Object other) {
        return other instanceof IntType;
    }

    @Override
    public IType deepCopy() {
        return new IntType();
    }

    @Override
    public IValue defaultValue() {
        return new IntValue(0);
    }

    @Override
    public String toString() {
        return this.type;
    }
}

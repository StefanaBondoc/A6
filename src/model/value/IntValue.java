package model.value;

import model.type.IType;
import model.type.IntType;

public class IntValue implements IValue {
    private  int value;

    public IntValue(int value) {
        this.value = value;
    }

    @Override
    public IType getType() {
        return new IntType();
    }

    @Override
    public IValue deepCopy() {
        return new IntValue(value);
    }

    public int getValue() {
        return this.value;
    }

    @Override
    public boolean equals(IValue other) {
        return other instanceof IntValue && ((IntValue) other).value == this.value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
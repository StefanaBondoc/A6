package model.statement;

import exceptions.DictException;
import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.expression.IExp;
import model.type.IType;
import model.type.StringType;
import model.value.IValue;
import model.value.StringValue;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CloseRFile implements IStmt{
    private IExp exp;

    public CloseRFile(IExp exp){
        this.exp = exp;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        IValue value;

        try {
            value = exp.evaluate(prg.getSymTable(), prg.getHeap());
        } catch (MyException e) {
            throw new MyException(e.getMessage());
        }

        if (!value.getType().equals(new StringType())) {
            throw new MyException("Expression is not a string");
        }

        StringValue stringValue = (StringValue) value;
        BufferedReader br;

        try {
            br = prg.getFileTable().get(stringValue);
        } catch (DictException e) {
            throw new MyException(e.getMessage());
        }
        if (br == null) {
            throw new MyException("File " + stringValue.getValue() + " is not opened");
        }

        try {
            br.close();
        } catch (IOException e) {
            throw new MyException("Error closing file: " + e.getMessage());
        }

        prg.getFileTable().put(stringValue, null);
        return prg;
    }

    @Override
    public IStmt deepCopy() {
        return new CloseRFile(exp.deepCopy());
    }

    @Override
    public String toString(){
        return "closeRFile(" + exp.toString() + ")";
    }

    @Override
    public IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException {
        IType typexp = exp.typecheck(typeEnv);
        if (typexp.equals(new StringType())) {
            return typeEnv;
        } else {
            throw new MyException("CloseRFile: requires a string expression");
        }
    }
}

package model.statement;

import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.expression.IExp;
import model.type.IType;
import model.type.StringType;
import model.value.IValue;
import model.value.StringValue;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class OpenRFile implements IStmt{
    private IExp exp;

    public OpenRFile(IExp exp){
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
        if (prg.getFileTable().isDefined(stringValue)) {
            throw new MyException("File already exists");
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(stringValue.getValue()));
            prg.getFileTable().put(stringValue, br);
        } catch (FileNotFoundException e) {
            throw new MyException("File not found" + e.getMessage());
        }

        return prg;
    }

    @Override
    public IStmt deepCopy() {
        return new OpenRFile(exp.deepCopy());
    }

    @Override
    public String toString(){
        return "openRFile(" + exp.toString() + ")";
    }

    @Override
    public IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException {
        IType typexp = exp.typecheck(typeEnv);
        if (typexp.equals(new StringType())) {
            return typeEnv;
        } else {
            throw new MyException("OpenRFile: requires a string expression, got " + typexp);
        }
    }
}

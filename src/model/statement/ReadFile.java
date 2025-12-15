package model.statement;

import exceptions.DictException;
import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.expression.IExp;
import model.type.IType;
import model.type.IntType;
import model.type.StringType;
import model.value.IValue;
import model.value.IntValue;
import model.value.StringValue;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile implements IStmt{
    private IExp exp;
    private String varName;

    public ReadFile(IExp exp, String varName){
        this.exp = exp;
        this.varName = varName;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        if (!prg.getSymTable().isDefined(varName)){
            throw new MyException("Variable "+varName+" is not defined");
        }

        IValue varValue;
        try {
            varValue = prg.getSymTable().get(varName);
        } catch (DictException e) {
            throw new MyException(e.getMessage());
        }

        if (!varValue.getType().equals(new IntType())) {
            throw new MyException("Type of variable "+varName+" is not int");
        }

        IValue fileNameValue;
        try {
            fileNameValue = exp.evaluate(prg.getSymTable(), prg.getHeap());
        } catch (MyException e) {
            throw new MyException(e.getMessage());
        }

        if (!fileNameValue.getType().equals(new StringType())) {
            throw new MyException("Type of variable "+varName+" is not string");
        }

        StringValue fileName = (StringValue) fileNameValue;
        BufferedReader br;
        try {
            br = prg.getFileTable().get(fileName);
        } catch (DictException e) {
            throw new MyException(e.getMessage());
        }

        if (br == null){
            throw new MyException("File "+fileName+" not found");
        }

        try {
            String line = br.readLine();
            IntValue val;
            if (line == null){
                val = new IntValue(0);
            } else  {
                try {
                    val = new IntValue(Integer.parseInt(line));
                } catch (NumberFormatException e) {
                    throw new MyException("Invalid integer format in file");
                }
            }

            try {
                prg.getSymTable().update(varName, val);
            } catch (DictException e) {
                throw new MyException(e.getMessage());
            }
        } catch (IOException e)  {
            throw new MyException("Error reading from file: " + e.getMessage());
        }

        return prg;
    }

    @Override
    public IStmt deepCopy() {
        return new ReadFile(exp.deepCopy(), varName);
    }

    @Override
    public String toString(){
        return "readRFile(" + exp.toString() + varName + ")";
    }

    @Override
    public IDict<String, IType> typecheck(IDict<String, IType> typeEnv) throws MyException {
        try {
            IType typevar = typeEnv.get(varName);
            IType typexp = exp.typecheck(typeEnv);

            if (!typexp.equals(new StringType())) {
                throw new MyException("ReadFile: requires a string expression as file path");
            }
            if (!typevar.equals(new IntType())) {
                throw new MyException("ReadFile: requires an int variable to store value");
            }
            return typeEnv;

        } catch (DictException e) {
            throw new MyException("ReadFile: Variable " + varName + " not found");
        }
    }
}

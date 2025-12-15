package model;

import model.adt.IDict;
import model.adt.IHeap;
import model.adt.IList;
import model.adt.IStack;
import model.statement.IStmt;
import model.value.IValue;
import model.value.StringValue;

import java.io.BufferedReader;
import java.util.Map;

public class ProgramState {
    private IStack<IStmt> execStack;
    private IDict<String, IValue> symTable;
    private IList<IValue> output;
    private IStmt originalProgram;
    private IDict<StringValue, BufferedReader> fileTable;
    private IHeap<Integer, IValue> heap;

    public IStack<IStmt> getExecStack() {
        return execStack;
    }

    public IDict<String, IValue> getSymTable() {
        return symTable;
    }

    public IList<IValue> getOutput() {
        return output;
    }

    public IDict<StringValue, BufferedReader> getFileTable() { return fileTable; }

    public  IHeap<Integer, IValue> getHeap() { return heap; }

    public ProgramState(IStack<IStmt> execStack, IDict<String, IValue> symTable, IList<IValue> output, IStmt originalProgram, IDict<StringValue, BufferedReader> fileTable, IHeap<Integer, IValue> heap) {
        this.execStack = execStack;
        this.symTable = symTable;
        this.output = output;
        this.originalProgram = originalProgram.deepCopy();
        this.fileTable = fileTable;
        this.heap = heap;

        this.execStack.push(originalProgram);
    }

    @Override
    public String toString() {
        StringBuilder exeStackStr = new StringBuilder();
        for (IStmt stmt : execStack.getList()) { // getReversed() is from your MyStack
            exeStackStr.append(stmt.toString()).append("\n");
        }

        StringBuilder symTableStr = new StringBuilder();
        for (Map.Entry<String, IValue> entry : symTable.getContent().entrySet()) {
            symTableStr.append(entry.getKey()).append(" --> ").append(entry.getValue().toString()).append("\n");
        }

        StringBuilder outStr = new StringBuilder();
        for (IValue val : output.getList()) {
            outStr.append(val.toString()).append("\n");
        }

        StringBuilder fileTableStr = new StringBuilder();
        for (StringValue filename : fileTable.getContent().keySet()) {
            fileTableStr.append(filename.toString()).append("\n");
        }

        StringBuilder heapStr = new StringBuilder();
        for (Map.Entry<Integer, IValue> entry : heap.getContent().entrySet()) {
            heapStr.append(entry.getKey()).append(" -> ").append(entry.getValue().toString()).append("\n");
        }

        return "ExeStack:\n" + exeStackStr.toString() +
                "SymTable:\n" + symTableStr.toString() +
                "Out:\n" + outStr.toString() +
                "FileTable:\n" + fileTableStr.toString() +
                "Heap:\n" + heapStr.toString() +
                "----------------------------------------\n";
    }
}

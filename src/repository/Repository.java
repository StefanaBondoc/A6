package repository;

import exceptions.MyException;
import model.ProgramState;
import model.adt.IDict;
import model.adt.IList;
import model.adt.IStack;
import model.statement.IStmt;
import model.value.IValue;

import java.io.*;
import java.util.*;

public class Repository implements IRepository {
    private List<ProgramState> programList;
    private String logFilePath;

    public Repository(ProgramState prg) {
        this.programList = new ArrayList<>();
        this.programList.add(prg);
    }

    public Repository(ProgramState prg, String logFilePath) {
        this.programList = new ArrayList<>();
        this.programList.add(prg);
        this.logFilePath = logFilePath;
    }

    public void setLogFilePath() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Log File Path");
        this.logFilePath = scanner.nextLine();
        scanner.close();
    }

    @Override
    public void addProgramState(ProgramState prg) {
        programList.add(prg);
    }

    @Override
    public ProgramState getCurrentProgramState() {
        return programList.getFirst();
    }

    @Override
    public void logProgramStateExec(ProgramState prg) throws MyException {
        if (logFilePath == null) {
            setLogFilePath();
        }
        PrintWriter logFile;
        try {
            logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)));
        } catch (IOException e) {
            throw new MyException("Error opening log file");
        }
        logFile.println(prg.toString());
        logFile.close();
    }
}

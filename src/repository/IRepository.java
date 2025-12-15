package repository;

import exceptions.MyException;
import model.ProgramState;

public interface IRepository {
    void addProgramState(ProgramState prg);
    ProgramState getCurrentProgramState();
    void logProgramStateExec(ProgramState prg) throws MyException;
}

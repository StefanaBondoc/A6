package controller;
import exceptions.MyException;
import exceptions.StackException;
import model.ProgramState;
import model.adt.IStack;
import model.statement.IStmt;
import model.value.IValue;
import model.value.RefValue;
import repository.IRepository;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Controller {
    private IRepository repository;
    private boolean displayFlag;

    public Controller(IRepository repository) {
        this.repository = repository;
        this.displayFlag = false;
    }

    public void setDisplayFlag(boolean value) {
        this.displayFlag = value;
    }
    // see here
    public ProgramState getCurrentProgramState() {
        return repository.getCurrentProgramState();
    }

    //Garbage Collector
    //this method retrieves all addresses currently used in a collection of values
    private List<Integer> getAddrFromSymTable(Collection<IValue> symTableValues) {
        return symTableValues.stream()
                .filter(v -> v instanceof RefValue)
                .map(v -> { RefValue v1 = (RefValue) v; return v1.getAddress(); })
                .collect(Collectors.toList());
    }

    //Safe Garbage Collector
    //Keeps addresses that are in the SymTable OR referenced by other Heap values
    private Map<Integer, IValue> safeGarbageCollector(List<Integer> symTableAddr, Map<Integer, IValue> heap) {
        // We need to find all reachable addresses.
        // 1. Start with addresses directly in Symbol Table.
        // 2. Add addresses referenced by the Heap values at those addresses.
        // (simple approach to get ALL addresses referenced by ANY value in the Heap + SymTable)

        List<Integer> heapReferencedAddresses = getAddrFromSymTable(heap.values());

        // combine SymTable addresses and Heap-referenced addresses
        List<Integer> allReferencedAddresses = Stream.concat(symTableAddr.stream(), heapReferencedAddresses.stream())
                .distinct()
                .collect(Collectors.toList());

        //iterates over the current heap entries using a stream
        //keeps only entries whose key is contained in allReferencedAddresses.
        //collects the filtered entries back into a Map<Integer, IValue> using each entry's key and value.
        return heap.entrySet().stream()
                .filter(e -> allReferencedAddresses.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public ProgramState oneStep(ProgramState prg) throws MyException {
        IStack<IStmt> stack = prg.getExecStack();
        if (stack.isEmpty()) {
            throw new MyException("Program state stack is empty");
        }

        IStmt currentStmt;
        try {
            currentStmt = stack.pop();
        } catch (StackException e) {
            throw new MyException("Error popping from stack: " + e.getMessage());
        }
        //
        return currentStmt.execute(prg);
    }

    public void allSteps() throws MyException {
        ProgramState currentProgram = repository.getCurrentProgramState();
        repository.logProgramStateExec(currentProgram);
        System.out.println("--- Initial Program State ---");
        System.out.println(currentProgram.toString());
        while (!currentProgram.getExecStack().isEmpty()) {
            //oneStep(currentProgram);
            currentProgram = oneStep(currentProgram);

            currentProgram.getHeap().setContent(
                    safeGarbageCollector(
                            getAddrFromSymTable(currentProgram.getSymTable().getContent().values()),
                            currentProgram.getHeap().getContent()
                    )
            );

            repository.logProgramStateExec(currentProgram);

            if (this.displayFlag) {

                System.out.println("--- Next Step ---");
                System.out.println(currentProgram.toString());
            }
        }

        // (check avoids printing it twice if the flag was on)
        if (!this.displayFlag) {
            //repository.logProgramStateExec(currentProgram);
            System.out.println("--- Final Program State ---");
            System.out.println(currentProgram.toString());
        }
    }
}

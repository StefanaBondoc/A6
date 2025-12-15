package model.adt;

import exceptions.StackException;
import java.util.List;

public interface IStack<T> {
    void push(T value);
    T pop() throws StackException;
    boolean isEmpty();
    int size();
    List<T> getList();
}

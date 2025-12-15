package model.adt;

import exceptions.ListException;

import java.util.List;

public interface IList<T> {
    void add(T element);
    T get(int index) throws ListException;
    List<T> getList();
}

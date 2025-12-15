package model.adt;

import exceptions.ListException;

import java.util.ArrayList;
import java.util.List;

public class MyList<T> implements IList<T> {
    private List<T> list;

    public  MyList() {
        list = new ArrayList<T>();
    }

    private int size() {
        return list.size();
    }

    @Override
    public void add(T element) {
        list.add(element);
    }

    @Override
    public T get(int index) throws ListException {
        if (index < 0 || index >= size()) {
            throw new ListException("Index out of bounds: " + index);
        }
        return list.get(index);
    }

    @Override
    public List<T> getList() {
        return this.list; // Return the actual list
    }

    @Override
    public String toString() {
        return list.toString();
    }
}

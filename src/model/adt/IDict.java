package model.adt;

import exceptions.ADTException;
import exceptions.DictException;

import java.util.Map;

public interface IDict<T1, T2> {
    void put(T1 key, T2 value);
    void update(T1 key, T2 value) throws DictException;
    T2 get(T1 key) throws DictException;
    boolean isDefined(T1 key);
    Map<T1, T2> getContent();

    IDict<T1, T2> deepCopy();
}

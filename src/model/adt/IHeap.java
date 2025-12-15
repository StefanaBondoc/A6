package model.adt;

import exceptions.MyException;
import model.value.IValue;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface IHeap<K, V> {
    V get(K key) throws MyException;
    void put(K key, V value);
    void remove(K key);
    boolean isDefined(K key);
    String toString();
    Map<K, V> getContent();
    List<V> getValues();
    void setContent(Map<K, V> dictionary);
    Integer allocate();
}

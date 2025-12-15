package model.adt;

import exceptions.MyException;
import model.value.IValue;

import java.util.*;

public class MyHeap<K, V> implements IHeap<K, V> {
    private Map<K, V> heap;
    private Integer firstFreeAddress;

    public MyHeap() {
        this.heap = new HashMap<>();
        this.firstFreeAddress = 1;
    }

    @Override
    public V get(K key) throws MyException {
        if (!this.isDefined(key)) {
            throw new MyException("Key not found in heap");
        }
        return this.heap.get(key);
    }

    @Override
    public void put(K key, V value) {
        this.heap.put(key, value);
    }

    @Override
    public void remove(K key) {
        this.heap.remove(key);
    }

    @Override
    public boolean isDefined(K key) {
        return this.heap.containsKey(key);
    }

    @Override
    public Map<K, V> getContent() {
        return this.heap;
    }

    @Override
    public List<V> getValues() {
        return new LinkedList<V>(this.heap.values());
    }

    @Override
    public void setContent(Map<K, V> heap) {
        this.heap = heap;
    }

    @Override
    public Integer allocate() {
        return this.firstFreeAddress++;
    }

    @Override
    public String toString() {
        if (this.heap.isEmpty()) {
            return "(the heap is empty)\n";
        }

        StringBuilder s = new StringBuilder();
        for (K key : this.heap.keySet()) {
            s.append(key.toString()).append(" -> ");
            s.append(this.heap.get(key).toString());
            s.append("\n");
        }
        return s.toString();
    }
}

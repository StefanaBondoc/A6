package model.adt;

import exceptions.DictException;

import java.util.HashMap;
import java.util.Map;

public class MyDict<T1, T2> implements IDict<T1, T2> {
    private Map<T1, T2> dict;

    public MyDict() {
        this.dict = new HashMap<T1, T2>();
    }

    @Override
    public void put(T1 key, T2 value) {
        dict.put(key, value);
    }

    @Override
    public void update(T1 key, T2 value) throws DictException{
        if (!isDefined(key)){
            throw new DictException("Key not found in dictionary: " + key);
        }
        dict.put(key, value);
    }

    @Override
    public T2 get(T1 key) throws DictException {
        if (!isDefined(key)){
            throw new DictException("Key not found in dictionary: " + key);
        }
        return dict.get(key);
    }

    @Override
    public boolean isDefined(T1 key) {
        return dict.containsKey(key);
    }

    public String toString(){
        return dict.toString();
    }

    @Override
    public Map<T1, T2> getContent() {
        return this.dict; // Return the actual map
    }

    @Override
    public IDict<T1, T2> deepCopy() {
        MyDict<T1, T2> result = new MyDict<>();
        for (T1 key : dict.keySet()) {
            result.put(key, dict.get(key));
        }
        return result;
    }
}

package singleresponsibility;

import java.util.ArrayList;
import java.util.List;

public class FakeStorage<T> {

    private List<T> collection = new ArrayList<>();

    public void add(T item) {
        collection.add(item);
    }

    public List<T> getAll() {
        return collection;
    }
}

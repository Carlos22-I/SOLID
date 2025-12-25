package singleresponsibility;

import java.util.List;

public class StudentRepository {

    private FakeStorage<Student> storage;

    public StudentRepository(FakeStorage<Student> storage) {
        this.storage = storage;
    }

    public void add(Student student) {
        storage.add(student);
    }

    public List<Student> getAll() {
        return storage.getAll();
    }
}

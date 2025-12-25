package singleresponsibility;

import java.util.List;

public class StudentDataInitializer {

    public static void initialize(StudentRepository repository) {
        repository.add(new Student(1, "Pepito Pérez", List.of(3.0, 4.5)));
        repository.add(new Student(2, "Mariana Lopera", List.of(4.0, 5.0)));
        repository.add(new Student(3, "José Molina", List.of(2.0, 3.0)));
    }
}

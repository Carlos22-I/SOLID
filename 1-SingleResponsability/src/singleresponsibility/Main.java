package singleresponsibility;

public class Main {

    public static void main(String[] args) {

        FakeStorage<Student> storage = new FakeStorage<>();
        StudentRepository repository = new StudentRepository(storage);

        StudentDataInitializer.initialize(repository);

        StudentCsvExporter exporter = new StudentCsvExporter();
        exporter.export(repository.getAll(), "Students.csv");

        System.out.println("Proceso completado");
    }
}

package main.java.com;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Classroom {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getStudents() {
        return students;
    }

    public Optional<Student> findById(Long id) {
        return students.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public List<Student> getPassedStudents() {
        return students.stream().filter(s -> s.getPassStatus().equals(PassStatus.PASSED.getLabel())).toList();
    }

    public Optional<Student> findTopStudent() {
        return students.stream().max(Comparator.comparing(Student::getScore));
    }

    public List<Student> searchByName(String word) {
        return students.stream().filter(s -> s.getName().equals(word)).toList();
    }
}

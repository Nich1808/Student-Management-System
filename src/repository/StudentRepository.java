package repository;

import model.Student;
import java.util.HashMap;
import java.util.Map;

public class StudentRepository {
    private Map<String, Student> students = new HashMap<>();

    public void add(Student s) {
        students.put(s.getId(), s);
    }

    public Student findById(String id) {
        return students.get(id);
    }

    public boolean exists(String id) {
        return students.containsKey(id);
    }

    public Map<String, Student> findAll() {
        return students;
    }
}

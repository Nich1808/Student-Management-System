package service;

import model.Student;
import repository.StudentRepository;

import java.util.Map;

public class StudentService {

    private final StudentRepository repo = new StudentRepository();

    public boolean addStudent(String id, String name) {
        if (!repo.exists(id)) {
            repo.add(new Student(id, name));
            return true;
        }
        return false;
    }

    public boolean addOrUpdateGrade(String id, String subject, double grade) {
        Student s = repo.findById(id);
        if (s != null) {
            s.addOrUpdateGrade(subject, grade);
            return true;
        }
        return false;
    }

    public Student getStudent(String id) {
        return repo.findById(id);
    }

    public Map<String, Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getTopPerformer(String subject) {
        Student top = null;
        double max = -1;

        for (Student s : repo.findAll().values()) {
            for (var entry : s.getGrades().entrySet()) {
                if (entry.getKey().equalsIgnoreCase(subject)) {
                    if (entry.getValue() > max) {
                        max = entry.getValue();
                        top = s;
                    }
                }
            }
        }
        return top;
    }

    public boolean studentExists(String id) {
        return repo.exists(id);
    }
}

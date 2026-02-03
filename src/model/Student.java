package model;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private String id;
    private String name;
    private Map<String, Double> grades = new HashMap<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addOrUpdateGrade(String subject, double grade) {
        grades.put(subject, grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (double g : grades.values()) sum += g;
        return sum / grades.size();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Map<String, Double> getGrades() { return grades; }
}

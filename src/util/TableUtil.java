package util;

import model.Student;
import java.util.Map;

public class TableUtil {

    public static void printStudentReport(Student s) {
        System.out.println("======================================");
        System.out.println("ID   : " + s.getId());
        System.out.println("Name : " + s.getName());
        System.out.println("--------------------------------------");
        System.out.printf("%-15s %-10s%n", "Subject", "Grade");

        for (Map.Entry<String, Double> e : s.getGrades().entrySet()) {
            System.out.printf("%-15s %-10.2f%n", e.getKey(), e.getValue());
        }

        System.out.println("--------------------------------------");
        System.out.printf("Average: %.2f%n", s.getAverage());
        System.out.println("======================================");
    }

    public static void printStudentAverage(Student s) {
        System.out.printf("%-10s %-15s %-10.2f%n",
                s.getId(), s.getName(), s.getAverage());
    }
    public static void printSingleSubject(Student s, String subject) {
        System.out.println("ID         NAME            " + subject);
        Double grade = s.getGrades().get(subject);
        String gradeStr = (grade != null) ? grade.toString() : "N/A";
        System.out.printf("%-10s %-15s %s%n", s.getId(), s.getName(), gradeStr);
    }
}

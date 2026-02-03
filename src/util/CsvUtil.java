package util;

import model.Student;
import service.StudentService;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;


public class CsvUtil {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";

    public static void importFromCsv(String fileName, StudentService service) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            String[] subjects = null;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                if (firstLine) {
                    subjects = new String[parts.length - 2];
                    System.arraycopy(parts, 2, subjects, 0, parts.length - 2);
                    firstLine = false;
                    continue;
                }

                if (parts.length < 2) continue;

                String id = parts[0].trim();
                String name = parts[1].trim();

                service.addStudent(id, name);

                for (int i = 2; i < parts.length; i++) {
                    if (!parts[i].trim().isEmpty()) {
                        try {
                            double grade = Double.parseDouble(parts[i].trim());
                            String subject = subjects[i - 2];
                            service.addOrUpdateGrade(id, subject, grade);
                        } catch (NumberFormatException e) {
                            System.out.println(YELLOW+"⚠ Invalid grade for " + id + " in " + subjects[i - 2]+ RESET);
                        }
                    }
                }
            }

            System.out.println(GREEN+"✔ Data imported successfully!"+RESET);

        } catch (IOException e) {
            System.out.println(RED+"Failed to read CSV: " + e.getMessage()+RESET);
        }
    }

    public static void exportToCsv(String fileName, StudentService service) {
        Map<String, Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println(RED+"No students to export"+RESET);
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            Set<String> subjects = new TreeSet<>();
            for (Student s : students.values()) {
                subjects.addAll(s.getGrades().keySet());
            }

            bw.write("ID,Name");
            for (String subject : subjects) {
                bw.write("," + subject);
            }
            bw.newLine();

            for (Student s : students.values()) {
                bw.write(s.getId() + "," + s.getName());
                for (String subject : subjects) {
                    Double grade = s.getGrades().get(subject);
                    bw.write("," + (grade != null ? grade : ""));
                }
                bw.newLine();
            }

            System.out.println(GREEN+"✔ CSV saved successfully"+RESET);

        } catch (IOException e) {
            System.out.println(RED+"Error saving CSV: " + e.getMessage()+RESET);
        }
    }
}

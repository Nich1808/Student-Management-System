package controller;

import model.Student;
import service.StudentService;
import util.CsvUtil;
import util.TableUtil;
import java.util.Scanner;

public class Main {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";

    static StudentService service = new StudentService();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("""
                ===== Student Grade Management =====
                1. Add new student
                2. Add / Update grades for a student
                3. Import data from a CSV-like format
                4. Get all students
                5. View student report 
                6. Find top performer in a specific subject
                7. Students below passing average
                8. Display class statistics
                0. Exit
                 ===================================""");
            System.out.print(BLUE+"Choose option: "+RESET);
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGrade();
                case 3 -> importCsv();
                case 4 -> getAllStudents();
                case 5 -> viewReport();
                case 6 -> topPerformer();
                case 7 -> belowPassing();
                case 8 -> classStats();
                case 0 -> {
                    System.out.println("Goodbye!");
                    System.exit(0);
                }

                default -> System.out.println(RED+"Invalid option!"+RESET);
            }
        }
    }

    static void addStudent() {
        System.out.print("Student ID: ");
        String id = sc.nextLine();
        System.out.print("Student Name: ");
        String name = sc.nextLine();

        boolean added = service.addStudent(id, name);
        if (added) {
            System.out.println(GREEN +"✔ Student added" + RESET);
            CsvUtil.exportToCsv("students.csv", service);
        } else {
            System.out.println(RED+"Student ID already exists!"+RESET);
        }
    }

    static void addGrade() {
        System.out.print("Student ID: ");
        String id = sc.nextLine();

        Student student = service.getStudent(id);
        if (student == null) {
            System.out.println(RED +"No student with this ID!" + RESET);
            return;
        }

        System.out.print("Subject: ");
        String subject = sc.nextLine().trim().toUpperCase();
        System.out.print("Grade: ");
        double grade = sc.nextDouble();
        sc.nextLine();

        service.addOrUpdateGrade(id, subject, grade);
        System.out.println(GREEN+"✔ Grade saved"+RESET);

        CsvUtil.exportToCsv("students.csv", service);
    }


    static void viewReport() {
        System.out.print("Student ID: ");
        String id = sc.nextLine();

        Student s = service.getStudent(id);
        if (s != null) TableUtil.printStudentReport(s);
        else System.out.println(RED+"Student not found"+RESET);
    }

    static void importCsv() {
        CsvUtil.importFromCsv("students.csv", service);
    }

    static void topPerformer() {
        System.out.print("Subject: ");
        String subject = sc.nextLine().trim().toUpperCase();

        Student s = service.getTopPerformer(subject);
        if (s != null) {
            System.out.println("Top Performer in " + subject + ":");
            TableUtil.printSingleSubject(s, subject);
        } else {
            System.out.println(RED+"No data for this subject"+RESET);
        }
    }


    static void classStats() {
        double max = -1, min = 101;
        int total = 0;

        for (Student s : service.getAllStudents().values()) {
            double avg = s.getAverage();
            max = Math.max(max, avg);
            min = Math.min(min, avg);
            total++;
        }

        System.out.println("========= Class Statistics =========");
        System.out.println("Total students : " + total);
        System.out.println("Highest average: " + max);
        System.out.println("Lowest average : " + min);
    }

    static void belowPassing() {
        System.out.print("Passing average: ");
        double pass = sc.nextDouble();
        sc.nextLine();

        System.out.println("ID         Name            Average");
        for (Student s : service.getAllStudents().values()) {
            if (s.getAverage() < pass) TableUtil.printStudentAverage(s);
        }
    }

    static void getAllStudents() {
        System.out.println("=========== All Students ===========");
        System.out.println("ID         Name            Average");
        for (Student s : service.getAllStudents().values()) {
            TableUtil.printStudentAverage(s);
        }
    }
}

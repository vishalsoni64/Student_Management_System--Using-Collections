package sms;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class SMS {
	
	static LinkedHashMap<Integer, Student> students = new LinkedHashMap<Integer, Student>();
    static Scanner sc = new Scanner(System.in);
 
    public static void main(String[] args) {
 
        int st;
        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            st = sc.nextInt();
 
            switch (st) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Wrong choice, try again");
            }
 
        } while (st != 6);
 
        sc.close();
    }
 
    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
 
        if (students.containsKey(roll)) {
            System.out.println("Student with this roll no already exists!!!");
            return;
        }
 
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Course: ");
        String course = sc.next();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
 
        Student s = new Student(roll, name, age, course, marks);
        students.put(roll, s);
        System.out.println("Student added");
    }
 
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found");
            return;
        }
 
        System.out.println("RollNo\tName\tAge\tCourse\tMarks");
        for (Student s : students.values()) {
            s.display();
        }
    }
 
    static void searchStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
 
        Student s = students.get(roll);
        if (s == null) {
            System.out.println("Not found");
        } else {
            s.display();
        }
    }
 
    static void updateStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
 
        Student s = students.get(roll);
        if (s == null) {
            System.out.println("Not found");
            return;
        }
 
        System.out.print("Enter new Name: ");
        s.name = sc.nextLine();
        System.out.print("Enter new Age: ");
        s.age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new Course: ");
        s.course = sc.nextLine();
        System.out.print("Enter new Marks: ");
        s.marks = sc.nextDouble();
 
        System.out.println("Student updated");
    }
 
    static void deleteStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
 
        if (students.remove(roll) != null) {
            System.out.println("Deleted");
        } else {
            System.out.println("Not found");
        }
    }	
    }


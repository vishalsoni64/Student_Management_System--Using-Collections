package sms;

public class Student {
	    int rollNo;
	    String name;
	    int age;
	    String course;
	    double marks;
	 
	    public Student(int rollNo, String name, int age, String course, double marks) {
	        this.rollNo = rollNo;
	        this.name = name;
	        this.age = age;
	        this.course = course;
	        this.marks = marks;
	    }
	 
	    public void display() {
	        System.out.println("RollNo      : " + rollNo); 
	        System.out.println("Name      : "+ name );
	        System.out.println("Age        : " + age );
	        System.out.println("Course     : " + course );
	        System.out.println("Marks      : " + marks);
	    }
	}



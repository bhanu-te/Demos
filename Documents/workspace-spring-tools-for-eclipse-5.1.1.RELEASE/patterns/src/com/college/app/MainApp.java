package com.college.app;

import java.util.Scanner;
import com.college.model.*;
import com.college.service.StudentService;

public class MainApp {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();

        System.out.print("Enter Student Id: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Course Name: ");
        String courseName = sc.nextLine();
        
        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();

        // Creating objects
        Person person = new Person(name, age, contact);
        Student student = new Student(studentId, department, courseName);
        student.setName(person.getName());
        student.setAge(person.getAge());
        student.setContactNumber(person.getContactNumber());

        Course course = new Course("C101", courseName, fee);

        StudentService service = new StudentService();
        double finalFee = service.calculateDiscountedFee(student, course.getCourseFee());

        // Display details
        student.displayDetails(course.getCourseFee(), finalFee);

        sc.close();
    }

}

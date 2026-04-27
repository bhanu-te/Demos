package com.college.model;

public class Student extends Person{
	
	 private String studentId;
	    private String department;
	    private String courseName;

	    // Default constructor
	    public Student() {}

	    // Parameterized constructor (only student fields)
	    public Student(String studentId, String department, String courseName) {
	        this.studentId = studentId;
	        this.department = department;
	        this.courseName = courseName;
	    }
	    
	    public String getStudentId() { return studentId; }
	    public void setStudentId(String studentId) { this.studentId = studentId; }

	    public String getDepartment() { return department; }
	    public void setDepartment(String department) { this.department = department; }

	    public String getCourseName() { return courseName; }
	    public void setCourseName(String courseName) { this.courseName = courseName; }

	    // Method to display student details
	    public void displayDetails(double originalFee, double discountedFee) {
	        System.out.println("--- Student Details ---");
	        System.out.println("Name: " + getName());
	        System.out.println("Age: " + getAge());
	        System.out.println("Contact: " + getContactNumber());
	        System.out.println("Student ID: " + studentId);
	        System.out.println("Department: " + department);
	        System.out.println("Course: " + courseName);
	        System.out.println("Original Fee: " + originalFee);
	        System.out.println("Final Payable Fee: " + discountedFee);
	    }
	
}

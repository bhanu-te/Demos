package com.constructors;

public class Studentresult {
	
	String studentName;
	int studentId;
	String courseName;
	double totalMarks;
	Studentresult(String studentName, int studentId, String courseName, double totalMarks) {
		
		this.studentName = studentName;
		this.studentId = studentId;
		this.courseName = courseName;
		this.totalMarks = totalMarks;
		
		System.out.println("Student Record Created Successfully");
	}
	
	void addMarks(double marks) {
		if(marks<=0) {
			System.out.println("Invalid marks entered");
			return;
		}else {
			totalMarks+=marks;
			System.out.println("marks Updated successfully");
		}
	}
	
	void calculateGrade() {
		
		if(totalMarks<=0) {
			System.out.println("Marks Not Accepted");
			return;
		}
		String grade;
		if(totalMarks>=90) {
			grade="A";
		}else if(totalMarks>=80 && totalMarks<=89) {
			grade="B";
		}else if(totalMarks>=70 && totalMarks<=79) {
			grade="C";
		}else if(totalMarks>=60 && totalMarks<=69) {
			grade="D";
		}else {
			grade="F";
		}
		
		System.out.println("total marks: "+totalMarks);
		System.out.println("Grade: "+grade);
		
	}
	
}

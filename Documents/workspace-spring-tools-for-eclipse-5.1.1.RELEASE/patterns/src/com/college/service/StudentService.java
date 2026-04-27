package com.college.service;

import com.college.model.Student;

public class StudentService {
	
	public double calculateDiscountedFee(Student student, double fee) {
        if(student.getDepartment().equalsIgnoreCase("IT")) {
            return fee - (fee * 0.10); // 10% discount
        }
        return fee; // No discount
    }
	
}

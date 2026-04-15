package com.constructors;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("===========Student Result ManageMent System===================");
		System.out.println("Enter student name:");
		String name = sc.nextLine();
		
		System.out.println("Enter Student id: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Student Course name: ");
		String course = sc.nextLine();
		
		System.out.println("Enter total marks: ");
		double firstMarks = sc.nextDouble();
		
		Studentresult obj = new Studentresult(name, id, course, firstMarks);
		
		boolean res=true;
		
		while(res) {
			System.out.println("\nSelect an Option from Below");
            System.out.println("1. Add more subject marks");
            System.out.println("2. Calculate Grade ");
            System.out.println("3. View total marks ");
            System.out.println("4. Exit");
            System.out.print("Enter your option [1-4]: ");
            
            int option = sc.nextInt();
            switch(option) {
            case 1:
            	System.out.println("Enter marks to be added:  ");
            	double marks = sc.nextDouble();
            	obj.addMarks(marks);
            	break;
            case 2:
            	obj.calculateGrade();
            	break;
            case 3:
            	System.out.println("Total marks: "+obj.totalMarks);
            	break;
            	
            case 4:
            	System.out.println("Thank You!");
            	res=false;
                break;
                
            default:
            	System.out.println("Invalid Input......");
            }
		}
		sc.close();
	}
}


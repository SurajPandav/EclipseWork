package com.wipro.view;

import java.util.Scanner;

import com.wipro.controller.EmployeeController;

public class EmployeeMain {

	public static void main(String[] args) {
		EmployeeController ec = new EmployeeController();
		Scanner sc = new Scanner(System.in);
		String ch =null;
		do {
		System.out.println("Enter your choice");
		System.out.println("1. Add Employee");
		System.out.println("2. View Employee");
	
		int choice = sc.nextInt();
		
		switch (choice) {
		case 1: {
			ec.addEmployee();
			break;
		}
		case 2: {
			ec.viewEmployee();
			break;
		}
		case 3: {
			break;
		}
		default: {
			System.out.println("Enter a proper choice :(");
			break;
		}
		}
		System.out.println("DO u want to continue? Y | y");
		ch = sc.next();
		}while(ch.equals("Y")  || ch.equals("y"));

	}

}

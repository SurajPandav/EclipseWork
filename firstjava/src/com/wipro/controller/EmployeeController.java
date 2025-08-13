package com.wipro.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.wipro.model.Employee;
import com.wipro.model.Salary;

public class EmployeeController {
	Employee emp;
	Scanner sc = new Scanner(System.in);
	Salary salary;
	List<Employee> emplist = new ArrayList();
	public void addEmployee() {
		emp = new Employee();
		System.out.println("Enter your empno");
		int eno =sc.nextInt();
		System.out.println("Enter your ename");		
		String ename=sc.next();
		
		emp.setEmpno(eno);
		emp.setEname(ename);
		salary = new Salary();
		System.out.println("Enter basic Salary");
		int basic = sc.nextInt();
		salary.setBasic(basic);
		salary.setHra();
		salary.setPf();
		salary.setGross();
		salary.setNet();
		emp.setSal(salary);
		emplist.add(emp);
		System.out.println("Employee Successfully Added !!!");
	}

	public void viewEmployee() {
		//System.out.println(emp.getEmpno() + "  " + emp.getEname());
		//System.out.println(emplist);
		Iterator<Employee> it = emplist.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}

}

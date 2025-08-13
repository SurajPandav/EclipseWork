package com.wipro;

public class Employee {
	int y =100;	//Instance Variable
	static int z = 500;   //Class Variable 
	Salary sal;     // HAS-A
	
	public void display() {
		System.out.println(y + " " + z);
	}
	
	public static void display2(Employee e) {
		System.out.println(e.y + " " + z);
	}
	
	public int display3() {
		
		return 10;
	}
	
	public Employee returnEmployee() {
		return new Employee();
	}
	
	public static void main(String[] args) {
		int x = 200;	//Local variable
		Employee emp = new Employee() ;   // class instantiation
		System.out.println("Hello " + x +  "  " + emp.y  +   "  " + z);
		
		emp.display();
		emp.display2(emp);
		int r =emp.display3();
		System.out.println(r);
		
		System.out.println(emp.display3());
		System.out.println(emp.returnEmployee());
		
	}

}

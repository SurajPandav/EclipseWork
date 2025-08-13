package com.springcore.withoutxml.l12;





public class Student {

	
	private Samosa samo;
	
	public void study() {
		samo.display();
		System.out.println("studying");
	}

	public Samosa getSamo() {
		return samo;
	}

	public void setSamo(Samosa samo) {
		this.samo = samo;
	}

	public Student(Samosa samo) {
		super();
		this.samo = samo;
	}
	
	
}

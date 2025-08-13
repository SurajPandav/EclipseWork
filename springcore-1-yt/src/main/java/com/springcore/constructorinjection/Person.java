package com.springcore.constructorinjection;

import java.util.List;

public class Person {
	
	private String pname;
	private int pid;
	private Certificate certi;
	private List<String> phone;
	
	public Person(String pname , int pid,Certificate certi,List<String> phone)
	{
		this.pname=pname;
		this.pid=pid;
		this.certi=certi;
		this.phone=phone;
	}
	
	@Override
	public String toString() {
		return this.pname+" : "+this.pid+"{ "+this.certi.cname+" }"+this.phone;
	}
	
	

}

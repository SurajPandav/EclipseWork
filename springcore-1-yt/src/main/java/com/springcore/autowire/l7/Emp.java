package com.springcore.autowire.l7;

//autowiring using annotaion @Autowired

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Emp {

	private String name;

	@Autowired
	@Qualifier("temp1")              //it used when you want byName autowiring
	private Address address;

	public Address getAddress() {
		return address;
	}

	//@Autowired  
	//@Qualifier("temp1")   //you can write here also  it will call setter method
	public void setAddress(Address address) {
		this.address = address;
		System.out.println("setter");
	}

	//@Autowired                              //  you can write here also it will call constructor
/***	public Emp(Address address) {
		super();
		this.address = address;
		System.out.println("inside constructor");
	}***/
	
	//@Autowired 
		public Emp(String name, Address address) {
			super();
			this.name = name;
			this.address = address;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}
	

	public Emp() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Emp [name=" + name + ", address=" + address + "]";
	}

	
	
	
}

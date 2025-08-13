package com.springcore.lifecycle;


//1st way
//use of lifecycle methods int() and destroy() using xml file

public class Samosa {

	private double price;
	
	public double getPrice() {
		return this.price;
	}
	
	public void setPrice(double price) {
		this.price=price;
	}
	
	public Samosa() {
		super();
	}
	
	public String toString() {
		return "samosa [price="+price+"]";
	}
	
	public void init() {
		System.out.println("inside init method of samosa");  //where all initialization work is done like connecting database etc 
	}
	                                              //these two method we need to declare in xml file 
	public void destroy() {
		System.out.println("inside destroy method of samosa"); // to destroy all 
	}
	
}

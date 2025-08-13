package com.springcore.constructorinjection;


//so  the values comes from ioc container or from xml file come as String so spring tries to find the constructor with string values if he gets that he calls that constructor but he dosent get that he calls the constructor which is declared at first. and this is ambiguity problem which we can solve by giving type,index in xml file while declaring value


public class Addition {

	private int x;
	private int y;
	
	public Addition(int x,int y) {
		System.out.println("int+int");
		this.x=x;
		this.y=y;
	}
	
	public Addition(double x,double y) {
		System.out.println("double+double");
		this.x=(int)x;
		this.y=(int)y;
	}
	
	
	public Addition(String x,String y) {
		System.out.println("string+string");
		this.x=Integer.parseInt(x);
		this.y=Integer.parseInt(y);
	}
	
	public void dosum() {
		System.out.println("sum is= "+(this.x+this.y));
	}
}

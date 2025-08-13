package com.springcore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

//2nd way
//use of lifecycle methods int() and destroy() by implementing InitializingBean,DisposableBean interfaces
//we dont need to declare init() and destroy() method in xml file

public class Pepsi implements InitializingBean,DisposableBean {

	private int price;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Pepsi() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Pepsi [price=" + price + "]";
	}
	
	
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("inside init method of pepsi"); 
	}
                                           //we dont need to declare init() and destroy() method in xml file                                                    
	
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("inside destroy method of pepsi");
	}

	
	
	
}

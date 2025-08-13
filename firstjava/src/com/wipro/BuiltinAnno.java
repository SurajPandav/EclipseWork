package com.wipro;

import java.util.List;
import java.util.ArrayList;

class Parent{
//	@Deprecated
//	public void method1() {
//		System.out.println("From method 1");
//	}
}

class Child extends Parent{
	
	@SuppressWarnings(value = { "unchecked" })
	public void addToList() {
		List list = new ArrayList<>();
		list.add(21);
		list.add("Abc");
		list.add(53.21);
		System.out.println(list);
	}	
}


public class BuiltinAnno {

	public static void main(String[] args) {
		Child c = new Child();
		//c.method1();
	}

}

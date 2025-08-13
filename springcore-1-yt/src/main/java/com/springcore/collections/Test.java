package com.springcore.collections;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ApplicationContext contex=new ClassPathXmlApplicationContext("com/springcore/collections/collectionconfig.xml");
		Employee em1=(Employee)contex.getBean("employee1");
		
		System.out.println(em1.getName());
		System.out.println(em1.getPhone());
		System.out.println(em1.getAddress());
		System.out.println(em1.getCourses());
		System.out.println(em1.getProps());
	}

}

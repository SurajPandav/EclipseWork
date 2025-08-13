package com.springcore.constructorinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/constructorinjection/ciconfig.xml");
		
		Person p1=(Person) context.getBean("Personb");
		
		System.out.println(p1);
		
		
		
		 Addition add1=(Addition)context.getBean("add");    //ambigyity problem eg 
	        add1.dosum();
	}

}

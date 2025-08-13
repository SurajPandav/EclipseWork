package com.springcore.standalone.collection.l8;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.autowire.l7.Emp;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ApplicationContext contex=new ClassPathXmlApplicationContext("com/springcore/standalone/collection/l8/scconfig.xml");
		
		
	Person p1=contex.getBean("person1",Person.class);     // this way we dont need to typecast
		System.out.println(p1);
		System.out.println(p1.getFeestru());
		
	}

}

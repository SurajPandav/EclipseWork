package com.springcore.stereotype.l9;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.standalone.collection.l8.Person;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ApplicationContext contex=new ClassPathXmlApplicationContext("com/springcore/stereotype/l9/sterioconfig.xml");
		
		Student s1=contex.getBean("student",Student.class);     // this way we dont need to typecast
		System.out.println(s1);
	}

}

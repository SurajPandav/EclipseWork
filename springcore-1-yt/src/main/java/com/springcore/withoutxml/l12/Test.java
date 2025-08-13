package com.springcore.withoutxml.l12;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.expressionlang.l11.Demo;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
ApplicationContext contex=new AnnotationConfigApplicationContext(Javaconfig.class);
		
		Student s1=contex.getBean("getStudent",Student.class);     // this way we dont need to typecast
		
		System.out.println(s1);
		s1.study();
	}

}

package com.springcore.expressionlang.l11;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.standalone.collection.l8.Person;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ApplicationContext contex=new ClassPathXmlApplicationContext("com/springcore/expressionlang/l11/Eplconfig.xml");
		
		Demo d1=contex.getBean("demo",Demo.class);     // this way we dont need to typecast
		
		System.out.println(d1);
		
		
	}

}

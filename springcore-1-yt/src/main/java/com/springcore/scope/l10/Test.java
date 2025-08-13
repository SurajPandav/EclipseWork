package com.springcore.scope.l10;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.standalone.collection.l8.Person;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ApplicationContext contex=new ClassPathXmlApplicationContext("com/springcore/scope/l10/scopeconfig.xml");
		
		Student s1=contex.getBean("student",Student.class);     // this way we dont need to typecast
		Student s2=contex.getBean("student",Student.class); 
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		Marks m1=contex.getBean("markbean",Marks.class);
		Marks m2=contex.getBean("markbean",Marks.class);
		
		System.out.println(m1.hashCode());
		System.out.println(m2.hashCode());
		
	}

}

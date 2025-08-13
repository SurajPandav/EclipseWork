package com.springcore.autowire.l6;

import org.springframework.beans.factory.annotation.CustomAutowireConfigurer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//Auto-wiring using xml

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		ApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/autowire/l6/autoconfig.xml");
		
		Emp emp1=(Emp)context.getBean("emp1");
	//	Emp emp1=context.getBean("emp1",Emp.class);      this way we dont need to typecast
		System.out.println("byName"+" "+emp1);
		
		
		Emp emp2=(Emp)context.getBean("emp2");
		System.out.println("byType"+" "+emp2);
		
		
		Emp emp3=(Emp)context.getBean("emp3");
		System.out.println("by constructor"+" " +emp3);
		
	}

}

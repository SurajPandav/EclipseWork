package com.springcore.autowire.l7;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//Auto-wiring using annotation

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		ApplicationContext contex=new ClassPathXmlApplicationContext("com/springcore/autowire/l7/autoconfig.xml");
		
		Emp emp1=(Emp)contex.getBean("emp1");
	//	Emp emp1=contex.getBean("emp1",Emp.class);      this way we dont need to typecast
		System.out.println(emp1);
		
		
		
		
	}

}

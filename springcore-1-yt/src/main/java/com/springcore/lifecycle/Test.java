package com.springcore.lifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AbstractApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/lifecycle/lifecycleconfig.xml");
		// we have used AbstractApplicationContext instead of ApplicationContext to get
		// registerShutdownHook (); method to call destroy() method

		
		//using xml file declaration
		Samosa s1 = (Samosa) context.getBean("life");
		System.out.println(s1);
		context.registerShutdownHook(); // it to call destroy method
		
		System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++");
		
		
		//implemention InitializingBean,DisposableBean interfaces
		Pepsi p1=(Pepsi)context.getBean("life1");
		System.out.println(p1);
		
	}

}

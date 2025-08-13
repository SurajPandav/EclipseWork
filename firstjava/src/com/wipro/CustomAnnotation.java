package com.wipro;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MyAnno{
	String value() default "default value";
	int number() default 0;
}

class MyClass{
	
	@MyAnno(value = "Deeps",number = 5)
	public void myMethod() {
		System.out.println("This method have my annotation");
	}
	
}
public class CustomAnnotation {

	public static void main(String[] args) {
		MyClass mc  = new MyClass();
		mc.myMethod();
		
		
		
		try {
			Class<?> myannoClass = Class.forName("com.wipro.MyClass");
			
			Method[] methods = myannoClass.getDeclaredMethods();
			for(Method m :methods) {
				
				System.out.println(m);
				if(m.isAnnotationPresent(MyAnno.class)) {
				MyAnno ma = m.getAnnotation(MyAnno.class);
				
				System.out.println("Method Name : " + m.getName());
				System.out.println(ma.value());
				System.out.println(ma.number());
				}
			}		
			
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		}
		
	}

}

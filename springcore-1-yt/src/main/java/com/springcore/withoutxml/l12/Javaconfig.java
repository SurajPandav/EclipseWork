package com.springcore.withoutxml.l12;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.springcore.withoutxml.l12")
public class Javaconfig {

	
	@Bean
	public Samosa getSamosa() {
		
		return new Samosa();
	}
	
	@Bean
	public Student getStudent() {
		Student student =new Student(getSamosa());
		
		return student;
	}
}

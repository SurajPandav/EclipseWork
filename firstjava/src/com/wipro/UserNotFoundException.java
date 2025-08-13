package com.wipro;

public class UserNotFoundException extends Exception {

	public UserNotFoundException() {
		
		System.out.println("UNF constru");
	}

	public UserNotFoundException(String message) {
		super(message);
		System.out.println(message);
	}

	@Override
	public String toString() {
		return "UserNotFoundException to string....." + super.getMessage(); 
	}
	
	

	
}

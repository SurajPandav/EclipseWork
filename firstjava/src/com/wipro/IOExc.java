package com.wipro;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class IOExc {


	public static void main(String[] args) throws IOException{
		System.out.println("Main Started");
		try {
		String un;
		String pw;
		
        InputStreamReader isr = new InputStreamReader(System.in); 
		BufferedReader br = new BufferedReader(isr);
		
		System.out.println("Enter Un ");
		un = br.readLine();
		System.out.println("Enter Pw");
		pw = br.readLine();
		
		if(un.equals("Deeps") && pw.equals("pass")) {
			System.out.println("Welcome " + un);
		}else {
			throw new UserNotFoundException("NOOO USERRRR FOUND now...");
		}
		
		}catch (UserNotFoundException e) {
			System.out.println("cathch" + e.getMessage());
		}finally {
			
			System.out.println("From Finally");
		}
		System.out.println("Main Ends");
	}


}

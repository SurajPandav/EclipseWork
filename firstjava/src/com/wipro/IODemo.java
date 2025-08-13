package com.wipro;
import java.io.*;

public class IODemo {

	public static void main(String[] args) throws IOException{
		System.out.println("Main Started");
		try {
		int x=0;
		int y=0; 
		int z=0;
		
        InputStreamReader isr = new InputStreamReader(System.in); 
		BufferedReader br = new BufferedReader(isr);
		
		System.out.println("Enter x");
		x = Integer.parseInt(br.readLine());
		System.out.println("Enter y");
		y = Integer.parseInt(br.readLine());
		
		z=x/y;
		System.out.println("abcd....");
		System.out.println(z);
		}catch (ArithmeticException e) {
			System.out.println("Dont divide by zero");
		}finally {
			
			System.out.println("From Finally");
		}
		System.out.println("Main Ends");
	}

}

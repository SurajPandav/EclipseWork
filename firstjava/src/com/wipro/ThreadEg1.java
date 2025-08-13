package com.wipro;

class First extends Thread{
	
	public void run() {
		System.out.println("Run Started");
		for(int i=1;i<=5;i++) {
			System.out.println("i = " + i);
		}
		System.out.println("Run Ended");
	}	
}

public class ThreadEg1 {

	public static void main(String[] args) {
		System.out.println("Main Started");
		First f1 = new First();
		f1.start();
		System.out.println("Main Ended");

	}

}

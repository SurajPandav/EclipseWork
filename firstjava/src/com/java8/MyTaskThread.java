package com.java8;


public class MyTaskThread implements Runnable{
	
	public void run() {
		Task task = new Task();
		task.print();
	}
 
}
 

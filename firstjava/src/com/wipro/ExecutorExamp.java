package com.wipro;

import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorExamp implements Callable<Integer>{

	private static Random random = new Random(System.currentTimeMillis());

	public Integer call() {
		int num = random.nextInt(100);
		try {
 
			System.out.println(Thread.currentThread().getName() + " gives " + num);
			Thread.sleep(1000);
		} catch (InterruptedException e) {
 
			e.printStackTrace();
		}
 
		return num;
	}
 

	public static void main(String[] args) {
		ExecutorService service = Executors.newFixedThreadPool(10);
		Future<Integer>[] future = new Future[10];
		for (int i = 0; i < future.length; i++) {
			future[i] = service.submit(new ExecutorExamp());
		}
		
		for(int i = 0; i < future.length; i++) {
			try {
				Integer  val= future[i].get();
				System.out.println("Returned Value from future:" + val);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			} catch (ExecutionException e) {
			
				e.printStackTrace();
			}
		}
		service.shutdown();
	}

}

package com.wipro;

import java.util.concurrent.CompletableFuture;

public class CompleteFuture {

	public static void main(String[] args) {
		String str="suraj";
		
		CompletableFuture<String> future = CompletableFuture.completedFuture(str);

		CompletableFuture<String> processedResult=future.thenApply(result -> {
		
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
			
				e.printStackTrace();
			}
			
		return result.toUpperCase();
		});
	
		processedResult.thenAccept(result ->{
			System.out.println("Processed Result : " + result);
		});
		
		
	}

}


package com.wipro.ds;

public class BigOnsquare {

	public static void main(String[] args) {
		int n=5;
		int sum=0;
		
		for(int i=0;i<n ;i++){      // 0 1 2 3 4    O(n)
		    for(int j=0;j<n ;j++){   // O(n)
		     sum+=i;
		   }
		}
		System.out.println(sum);
	}

}

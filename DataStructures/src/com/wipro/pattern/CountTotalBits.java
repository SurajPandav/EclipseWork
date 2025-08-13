package com.wipro.pattern;

public class CountTotalBits {

	public static int countBits(int n) {
		
		int count=0;
		int i=0;
		n+=1;
		
		while((1<<i)<n) {
			int totalpairs=n/(1<<(i+1));
			
			int remaindr=n%(1<<(i+1));
			
			count+=totalpairs*(1<<i);
			
			if(remaindr>(1<<i)) {
				count+=remaindr-(1<<i);
			}
			i++;
		}
		return count;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n=5;
		System.out.println(countBits(n));
	}

}

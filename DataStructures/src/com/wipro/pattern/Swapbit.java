package com.wipro.pattern;

public class Swapbit {

	public static int swapb(int n,int i,int j) {
		int biti=(n>>i)&1;
		int bitj=(n>>j)&1;
		
		if(biti!=bitj) {
			n ^=(1<<i)|(1<<j);
		}
		
	return n;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(swapb(9,1,3));
	}

}

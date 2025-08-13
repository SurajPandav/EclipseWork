package com.wipro.pattern;

public class CountOne {

	public static int countOnes(int n) {
		int count=0;
		while(n>0) {
			count+=n&1;
			n>>=1;
		}
		
		return count;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n=13;
		System.out.println("Binary of No "+n+" is "+Integer.toBinaryString(n));
		System.out.println("count of 1 bits is:"+countOnes(n));
	}

}

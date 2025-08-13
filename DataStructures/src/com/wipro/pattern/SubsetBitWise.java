package com.wipro.pattern;

public class SubsetBitWise {

	public static void subsetbit(int[] num) {
		
		int n=num.length;
		for(int i=1;i<(1<<n);i++) {
			int subsetAnd=num[0];
			for(int j=0;j<n;j++) {
				if((i&(1<<j))!=0) {
					subsetAnd &=num[j];
				}
			}
		}
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

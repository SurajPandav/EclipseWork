package com.wipro.pattern;

import java.util.List;

public class KnapsackProblem01 {
	
	public static void main(String[] args) {
		
		int capacity =8;
		int[] values= {1,2,5,6};
		int[] weights = {2,3,4,5};
		int n = values.length;
		
		int maxValue= knapsack(capacity,weights,values, n);
		System.out.println("Maximum value that can be obtained :"+ maxValue);
		
	}

	private static int knapsack(int capacity, int[] weights, int[] profits, int n) {
		int[][] t =new int[n+1][capacity+1];
		
		for(int rownum =0 ;rownum<=n; rownum++) {
			for(int colnum =0; colnum <=capacity ; colnum++) {
				if(rownum ==0 || colnum ==0) {
					t[rownum][colnum] =0;
				}else if(weights[rownum-1] <= colnum) {
					t[rownum][colnum] =  Math.max(t[rownum-1][colnum], profits[rownum -1] +
							t[rownum -1][colnum -weights[rownum-1]]);
					
				}else {
					t[rownum][colnum] = t[rownum-1][colnum];
				}
			}	
		}
		
//		List<Integer> itemsIncluded  = findItemsIncluded(t,weights,profits,n,capacity);
//		System.out.println("Items included in the knapsack :" + itemsIncluded);
		return t[n][capacity];
	}
//
//	private static List<Integer> findItemsIncluded(int[][] t, int[] weights, int[] profits, int n, int capacity) {
//
//		return null;
//	}
}

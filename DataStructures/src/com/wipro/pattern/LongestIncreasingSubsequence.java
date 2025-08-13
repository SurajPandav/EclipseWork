package com.wipro.pattern;

import java.util.Arrays;

public class LongestIncreasingSubsequence {

	public static void main(String[] args) {
		int[] nums = {100,10,22,9,33,21,50,41,60,80,4};
		int length = lengthOfLIS(nums);
		System.out.println("Length of LIS : " + length);

	}

	private static int lengthOfLIS(int[] nums) {
		int n = nums.length;
		
		if(n==0) return 0;
		
		int[] dp =new int[n];
		Arrays.fill(dp, 1);
		
		for(int i=1 ; i<n;i++) {
			for(int j=0;j <i;j++) {
				if(nums[i] > nums[j]){
					dp[i] = Math.max(dp[i], dp[j]+1);					
				}			
			}			
		}
		
		int maxLis = Arrays.stream(dp).max().getAsInt();
		
		
		return maxLis;
	}

}
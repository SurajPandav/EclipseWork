package com.wipro.backtrack;

public class SubsetSum {

	public static void main(String[] args) {
		int[] set = {3,34,4,12,5,2};
		int sum =36;
		
		int n = set.length;
		
		if(isSubsetSum(set,sum,n)) {
			System.out.println("Found sum");
		}else {
			System.out.println("Not Found");
		}

	}

	private static boolean isSubsetSum(int[] set, int sum, int n) {
		if(sum == 0) return true;
		if(n ==0 && sum !=0)return false;
		
		if(set[n-1] > sum) {
			return isSubsetSum(set,sum, n-1);
		}
			
		return isSubsetSum(set, sum,n-1) || isSubsetSum(set, sum - set[n-1],n-1);
	}

}


package com.wipro.backtrack;

public class OptimalBinarySearchTree {

	public static void main(String[] args) {
		int[] keys = { 10, 20, 30 };
		int[] freq = { 3, 2, 5 };

		int minCost = optimalbst(keys, freq);
		System.out.println("Minimum Cost : " + minCost);

	}

	private static int optimalbst(int[] keys, int[] freq) {
		int n = keys.length;
		System.out.println("n = " + n);
		int[][] dp = new int[n][n];

		for (int len = 1; len <=n; len++) {
			System.out.println("len : " + len);
			for (int i = 0; i <= n - len; i++) {
				int j = i + len - 1;
				dp[i][j] = Integer.MAX_VALUE;

				int sumWeight = getFreqSum(freq, i, j);
				//System.out.println("sumWeight" + sumWeight);

				for (int r = i; r <= j; r++) {
					int leftCost = (r > i) ? dp[i][r - 1] : 0;
					
					int rightCost = (r < j) ? dp[r + 1][j] : 0;
					System.out.println("LeftCost :" +leftCost + "  -- " + "Right Cost " + rightCost);
					
					dp[i][j] = Math.min(dp[i][j], leftCost + rightCost + sumWeight);
				}
			}
		}

		return dp[0][n - 1];
	}

	private static int getFreqSum(int[] freq, int i, int j) {
		int sum = 0;
		for (int k = i; k <= j; k++) {
			sum += freq[k];
		}
		return sum;
	}

}

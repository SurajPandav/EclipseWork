package com.wipro.pattern;

public class LongestCommonSubsequence {

	public static void main(String[] args) {
		String str1 = "babbab";
		String str2 = "abaaba";

		int length = longestCommonSubsequence(str1, str2);
		System.out.println("Length of the common substr :" + length);
          //lcsPrint(str1,str2);
	}

	private static int longestCommonSubsequence(String str1, String str2) {
		int m = str1.length();
		int n = str2.length();
		int[][] dp = new int[m + 1][n + 1];

		for (int i = 0; i <= m; i++) {
			for (int j = 0; j <= n; j++) {
				if (i == 0 || j == 0) {

					dp[i][j] = 0;
				} else if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
					dp[i][j] = 1 + dp[i - 1][j - 1];
				} else {
					dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
				}
			}
		}
		
		lcsPrint(str1,str2,dp);
		return dp[m][n];
	}
	
	public static void lcsPrint(String s1,String s2,int[][]dp) {
		
		int i=s1.length();
		int j=s2.length();
		
		StringBuilder lcs=new StringBuilder();
		
		while(i>0 && j>0) {
			if(s1.charAt(i-1)==s2.charAt(j-1))
			{
				lcs.append(s1.charAt(i-1));
				i--;
				j--;
			}
			else if (dp[i-1][j]>dp[i][j-1]) {
				i--;
			}
			else {
				j--;
			}
		}
		
		System.out.println(lcs.reverse().toString());
	}

}

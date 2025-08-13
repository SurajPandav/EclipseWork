package com.wipro.pattern;

public class NaivePatternSearching {

	public static void main(String[] args) {
		String text = "I Love Cats";
		String pattern = "Cats";
		search(text, pattern);
	}

	private static void search(String text, String pattern) {
		int strleng = text.length();
		int patleng = pattern.length();
		
		for(int i=0;i<=strleng-patleng;i++)
		{
			int j;
			for(j=0;j<patleng;j++) {
				if(text.charAt(i+j)!=pattern.charAt(j))
				{
					break;
				}
				
			}
			
			if(j==patleng) {
				System.out.println("Found at index :"+i);
			}
		}

	}

}

package com.wipro.pattern;

public class FindNonRepeatXor {

	
	public static int [] findNum(int[] n) {
		
		int xor=0;
		
		for(int num:n) {
			xor ^=num;
		}
		
		int rmsetbit=xor&-xor;
		
		int [] result=new int[2];
		for(int num:n) {
			if((num & rmsetbit)==0) {
				result[0] ^=num;
			}else {
				result[1] ^=num;
			}
		}
		
		return result;
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] arr= {2,4,7,9,2,4,6,7};
		
		int [] result=findNum(arr);
		
		System.out.println(result[0]+" "+result[1]);
	}

}

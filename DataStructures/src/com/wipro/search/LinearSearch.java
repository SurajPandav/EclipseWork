package com.wipro.search;

import java.util.Scanner;

public class LinearSearch {

	
	public static void main(String[] args) {
	
		int [] arr= {4,2,3,6,7,5,9,11,34,1};
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number to search\n ");
		int target=sc.nextInt();
		
		int index=linearSearch(arr,target);
		
		if(index!=-1)
		{
			System.out.println("Element is at index :"+index);
			
		}else
			System.out.println("Not Found");
		
	}
	
	public static int linearSearch(int [] arr,int target) {
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==target)
			{
				return i;
			}
		}
		
		return -1;
	}
}

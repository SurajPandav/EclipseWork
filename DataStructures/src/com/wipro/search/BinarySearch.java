package com.wipro.search;

import java.util.Scanner;

public class BinarySearch {

	public static void main(String[] args) {
		
		int [] arr= {1,2,3,4,6,9,11,16,20};
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number to search\n ");
		int target=sc.nextInt();
		
		int index=binarySearch(arr,target);
		
		if(index!=-1)
		{
			System.out.println("Element is at index :"+index);
			
		}else
			System.out.println("Not Found");
		
	}
	
	public static int binarySearch(int [] arr,int target) {
		
		int left=0;
		int right=arr.length-1;
		
		while(left<=right) {
			int mid=left+(right-left)/2;
			if(target==arr[mid])
			{
				return mid;
			}
			if(arr[mid]<target) {
				left=mid+1;
			}else {
				right=mid-1;
			}
		}
		
		return -1;
	}
}

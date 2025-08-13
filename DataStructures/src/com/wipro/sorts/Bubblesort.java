package com.wipro.sorts;

import java.util.Arrays;

public class Bubblesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int [] arr= {6,9,1,7,4,3,2,8};

bubblesort(arr);

System.out.println(Arrays.toString(arr));
		
	}
	
	private static void bubblesort(int [] arr) {
		for(int i=arr.length-1;i>0;i--) {
			for(int j=0;j<i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
	}

}

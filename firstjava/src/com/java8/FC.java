package com.java8;

interface One{
	public int add(int a,int b);
}

public class FC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		One one = (a ,b) -> {
			return a+b;
		};
		
		System.out.println(one.add(45, 89));
		
	}

	

}

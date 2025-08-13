package com.wipro;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GenLBUB {

	// Lower bound -- Integer
	public static void addNumToList(List<? super Integer> list) {
		for (int i = 0; i < 10; i++) {
			list.add(i);
		}
		System.out.println(list);
	}
	//Upperbound -  Number
	public static void sumOfNumbers(List<? extends Number> list) {
		double d = 0;
		for (Number n : list) {
			d = d + n.doubleValue();

		}
		System.out.println(d);

	}

	public static void main(String[] args) {
		List<Number> list1 = new ArrayList<>();
		addNumToList(list1);
		List<Object> list2 = new ArrayList<>();
		addNumToList(list2);
		//List<Float> list3 = new ArrayList<>();
		//addNumToList(list3);
		List<Float> list4 = new ArrayList();
		list4.add(4.5f);
		list4.add(1.5f);
		list4.add(2.5f);
		sumOfNumbers(list4);
		
		List<Integer> list5 = Arrays.asList(1,2,3,4,5);
		sumOfNumbers(list5);
		
	}

}

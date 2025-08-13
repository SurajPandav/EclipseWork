package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Stream7 {

	public static void main(String[] args) {
		List<String> strlist = Arrays.asList("Rat", "Cat", "Lion", "Tiger", "", "Elephant");
		System.out.println(strlist);

		long count = 0;
		count = getCountStrWithLength3(strlist);
		System.out.println("getCountStrWithLength3 :" + count);

		count = getCountEmptyStr(strlist);
		System.out.println("getCountEmptyStr :" + count);

		List<String> fstr = getListofStringsWithoutEmptyStr(strlist);
		System.out.println("getListofStringsWithoutEmptyStr :" + fstr);

		List<Integer> intlist = Arrays.asList(1, 3, 4, 8, 6, 9, 7, 2);
		System.out.println("intlist " + intlist);

		int sum = getSum(intlist);
		System.out.println("Sum " + sum);

		int maxvalue = getMax(intlist);
		System.out.println("Max " + maxvalue);

	}

	// 1, 3, 4, 8, 6, 9, 7, 2
	private static int getMax(List<Integer> intlist) {
		int max = (int) intlist.get(0); // 1
		for (int i = 0; i < intlist.size(); i++) {
			Integer num = intlist.get(i);
			if (num.intValue() > max) {
				max = num.intValue();
			}
		}
		return max;
	}

	private static int getSum(List<Integer> intlist) {
		int sum = (int) intlist.get(0);
		for (int i = 1; i < intlist.size(); i++) {
			sum = sum + intlist.get(i);
		}
		return sum;
	}

	private static List<String> getListofStringsWithoutEmptyStr(List<String> strlist) {
		List fstr = new ArrayList();
		for (String str : strlist) {
			if (!str.isEmpty()) {
				fstr.add(str);
			}
		}
		return fstr;
	}

	private static long getCountEmptyStr(List<String> strlist) {

		int counter = 0;
		for (String str : strlist) {
			if (str.isEmpty()) {
				counter++;
			}
		}

		return counter;
	}

	private static long getCountStrWithLength3(List<String> strlist) {
		int counter = 0;
		for (String str : strlist) {
			System.out.println(str);
			if (str.length() == 3) {
				counter++;
			}
		}
		return counter;
	}


}

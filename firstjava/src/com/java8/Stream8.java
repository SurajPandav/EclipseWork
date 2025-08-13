package com.java8;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class Stream8 {

	public static void main(String[] args) {
		List<String> strlist = Arrays.asList("Rat", "Cat", "Lion", "Tiger", "", "Elephant");
		System.out.println(strlist);
		
		long count  = strlist.stream().filter(str -> str.length() ==3).count();
		System.out.println("Str count with len 3 :" + count);
		
		long count1  = strlist.stream().filter(str -> str.isEmpty()).count();
		System.out.println("Empty Str count  :" + count1);
		
		
		List<String> fstr = strlist.stream()
				.filter(str -> !str.isEmpty())
				.collect(Collectors.toList());
		System.out.println("fstr  " + fstr);


		List<Integer> intlist = Arrays.asList(1, 3, 4, 8, 6, 9, 7, 2);
		System.out.println("intlist " + intlist);
		
		IntSummaryStatistics stats = intlist.stream().mapToInt(i -> i).summaryStatistics();
		System.out.println(stats.getCount());
		System.out.println(stats.getSum());
		System.out.println(stats.getMax());
	
	}

}

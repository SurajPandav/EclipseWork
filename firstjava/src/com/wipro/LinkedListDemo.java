package com.wipro;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class LinkedListDemo {

	public static void main(String[] args) {
		
		List lin = new LinkedList<>();
		//List<E> lin = new ArrayList();
		lin.add(new Integer(10));   //Boxing
		lin.add(20);		//AutoBoxing
		lin.add(30);
		lin.add(50);
		lin.add(40);
		lin.add(30);
		lin.add(null);
		System.out.println(lin);
		
		Set set = new TreeSet<>();
		//set.add("one");
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(50);
		set.add(40);
		set.add(30);
		
		System.out.println(set);
		
		Map<String,Integer> map = new TreeMap<String,Integer>();
		map.put("A",10);
		map.put("D",40);
		map.put("B",20);
		map.put("G",null);
		map.put("C",30);		
		map.put("E",30);
		map.put("E",50);
		map.put("F",30);
		//map.put(null, 70);
		map.put("1",1);
		//map.put(3.14, "pi" );		
		
		System.out.println(map);
	}

}











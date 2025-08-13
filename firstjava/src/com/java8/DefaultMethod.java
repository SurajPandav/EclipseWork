package com.java8;

interface Inter	{
public int add();

public default void display() {
	System.out.println("Displaying....");
}
}

public class DefaultMethod implements Inter {

public static void main(String[] args) {
	
	Inter i = new DefaultMethod();
	System.out.println(i.add());
	i.display();
}
@Override
public int add() {

	return 1+2;
}

}

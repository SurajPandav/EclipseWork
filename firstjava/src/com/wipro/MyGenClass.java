package com.wipro;

class GenericClass<T1,T2>{
	
	T1 name;
	T2 value;
	
	public GenericClass(T1 name, T2 value) {
		this.name =name;
		this.value =value;
	}
	
	public T1 getName() {
		return name;
	}
	
	public T2 getValue() {
		return value;
	}
	
	public static<A, B> void display(A a , B b) {
		System.out.println(a.getClass().getName());
		System.out.println(b.getClass().getName());
	}
}
public class MyGenClass {

	public static void main(String[] args) {
		GenericClass<String, Integer> gc = new GenericClass("Deeps", 11);
		System.out.println(gc.getName());
		System.out.println(gc.getValue());
		gc.display("Hello", 50.50f);

	}

}

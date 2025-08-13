package com.wipro.linear;

import com.wipro.linear.Stack.Node;

public class Queue {

	private Node first;
	private Node last;
	private int length;
	
	class Node {
		int value;
		Node next;

		public Node(int value) {
			super();
			this.value = value;
		}
	}
	
	
	public Queue(int value) {
		super();
		Node newNode = new Node(value);
		
		first = newNode;
		last = newNode;
		
		length = 1;
	}
	
	public void getFirst() {
		 System.out.println("First:"+first.value);
	}


	public void getLast() {
		 System.out.println("Last :"+last.value);
	}
	
	public void enque(int value)
	{
		Node newnode=new Node(value);
		if(length==0) {
			first=newnode;
			last=newnode;
			
		}
		else
		{
			last.next=newnode;
			last=newnode;
		}
		length++;
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

package com.wipro.linear;



public class Stack {

	
	private Node top;
	private int height;
	
	class Node {
		int value;
		Node next;

		public Node(int value) {
			super();
			this.value = value;
		}
	}
	
	
	public Stack(int value) {
		super();
		Node newNode = new Node(value);
		//System.out.println("Node :" +newNode);
		top = newNode;
		
		height = 1;
	}
	
	
	
	public void getTop() {
		 System.out.println("Top :"+top.value);
	}


	public void getHeight() {
		 System.out.println("Height :"+height);
	}
	
	
	public void push(int value)
	{
		Node newnode=new Node(value);
		if(height==0)
			top=newnode;
		else
		{
			newnode.next=top;
			top=newnode;
		}
		height++;
	}
	
	public Node pop()
	{
		
		if(height==0)
			return null;
		
			Node temp=top;
			top=top.next;
			temp.next=null;
			height--;
			
			return temp;
		
		
	}
	
	
	public int peek()
	{
		if(top==null)
		{	System.out.println("stack empty");
		return -1;
		}
		return top.value;
	}
	
	public boolean isEmpty()
	{
		return height==0;
	}
	public void printStack() {
		Node temp =top;
		System.out.println("\n");
		getTop();
		getHeight();
		
		System.out.println("Items in stack :");
		while(temp !=null) {
			System.out.print("\n" +temp.value);
			temp=temp.next;
		}
	}
	




	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stack s1=new Stack(11);
		
//		s1.getHeight();
//		s1.getTop();
		
		s1.push(3);
		s1.push(8);
		s1.push(16);
		s1.push(99);
		//s1.printStack();
		
		System.out.println("popped element =:"+s1.pop().value);
		s1.printStack();
		System.out.println("\nPeek element="+s1.peek());
		System.out.println("\nIsEmpty ?="+s1.isEmpty());
	}

}

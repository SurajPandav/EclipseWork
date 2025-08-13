package com.wipro.linear;

import com.wipro.linear.LinkedList.Node;

public class DoubleLinkedList {
	private Node head;
	private Node tail;
	private int length;

	class Node {
		int value;
		Node next;
		Node prev;

		public Node(int value) {
			
			this.value = value;
		}
	}
	public DoubleLinkedList(int value) {
		super();
		Node newNode = new Node(value);
		
		head = newNode;
		tail = newNode;
		length = 1;
	}
	
	public void getHead() {
		System.out.println("Head :" + head.value);
	}
	public void getTail() {
		System.out.println("Tail : " + tail.value);
	}
	public void getLength() {
		System.out.println("Length  :" +  length);
	}
	
	public void append(int value)
	{
		Node newNode=new Node(value);
		
		
		if(length==0)
		{
			head=newNode;
			tail=newNode;
		}
		else {
			tail.next=newNode;
			newNode.prev=tail;
			tail=newNode;
		}
		length++;
		
	}
	
	public void prepend(int value)
	{
		Node newNode=new Node(value);
		
		
		if(length==0)
		{
			head=newNode;
			tail=newNode;
		}
		else {
			newNode.next=head;
			head.prev=newNode;
			head=newNode;
		}
		length++;
		
	}
	
	public Node removeLast()
	{
		if(length==0)
		{
			return null;
		}
		Node temp=tail;
		if(length==1) {
			head=null;
			tail=null;
		}
		else {
			tail=tail.prev;
			tail.next=null;
			temp.prev=null;
		}
		
		length--;
		return temp;
	}
	
	
	public Node removeFirst() {
		
		if(length==0)
		{
			return null;
		}
		Node temp=head;
		if(length==1) {
			head=null;
			tail=null;
		}
		else {
			head=head.next;
			head.prev=null;
			temp.next=null;
		}
		length--;
		return temp;
	}
	
	public Node get(int index) {
		if(index<0 || index>=length) {
			return null;
		}
		
		Node temp=head;
		if(index<length/2)
		{
			for(int i=0;i<index;i++)
			{
				System.out.println("\nmoving forward");
				temp=temp.next;
			}
		}else
		{
			temp=tail;
			for(int i=length-1;i>index;i--)
			{
				System.out.println("\nmoving backward");
				temp=temp.prev;
			}
		}
		return temp;
	}
	
	public boolean insert(int index, int value) {
		if(index <0 || index >=length) {
			return false;
		}
		if(index == 0) {
			prepend(value);
			return true;
		}
		if(index == length) {
			append(value);
			return true;
		}
		
		Node newNode = new Node(value);
		Node before = get(index -1);
		Node after=before.next;
		newNode.prev = before;
		newNode.next = after;
		before.next=newNode;
		after.next=newNode;
		length++;
		return true;		
	}
	
	public Node remove(int index) {
		if(index <0 || index >=length) {
			return null;
		}
		if(index == 0) {
			
			return removeFirst();
		}
		if(index == length-1) {
			
			return removeLast();
		}
		
		Node temp= get(index);
		temp.next.prev=temp.prev;
		temp.prev.next=temp.next;
		temp.next=null;
		temp.prev=null;
		
		
		length--;
		return temp;
		
	}
	
	
	public void printList() {
		Node temp =head;
		System.out.println("\n");
		getHead();
		getTail();
		getLength();
		System.out.println("Items in list :");
		while(temp !=null) {
			System.out.print("--->" +temp.value + " \t");
			temp=temp.next;
		}
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DoubleLinkedList dll=new DoubleLinkedList(11);
		
//		dll.getHead();
//		dll.getTail();
//		dll.getLength();
		
		dll.append(3);
		dll.append(7);
		dll.append(23);
		//System.out.println(" Last element Removed :"+dll.removeLast().value);
		dll.prepend(99);
		//System.out.println("First element Removed :"+dll.removeFirst().value);
		dll.printList();
		
		//dll.remove(2);
		
		dll.insert(3, 89);
		dll.printList();
		//System.out.println("element at index:"+dll.get(3).value);
	}

}

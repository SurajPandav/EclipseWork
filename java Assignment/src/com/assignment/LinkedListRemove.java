package com.assignment;

public class LinkedListRemove {
	private Node tail;
	private Node head;
	private int length;

	class Node {
		int value;
		Node next;

		public Node(int value) {
			super();
			this.value = value;
		}
	}

public LinkedListRemove(int value) {         
	super(); 
   Node newNode = new Node(value);         
   head = newNode;         
   tail = newNode;         
   length = 1; 
}

	public void removeDuplicates() {
		Node current = head;
		while (current != null && current.next != null) {
			if (current.value == current.next.value) {
				current.next = current.next.next;
				length--;
			} else {
				current = current.next;
			}
		}
	}

	public static void main(String[] args) {
		LinkedListRemove ll = new LinkedListRemove(4);
		ll.append(9);
		ll.append(9);
		ll.append(5);
		ll.append(5);
		ll.printList();
		ll.removeDuplicates();
		ll.printList();
	}

	public void append(int value) {
		Node newNode = new Node(value);
		if (length == 0) {
			head = newNode;
			tail = newNode;
		} else {
			tail.next = newNode;
			tail = newNode;
		}
		length++;
	}

	public void printList() {
		Node temp = head;
		while (temp != null) {
			System.out.print("--->" + temp.value);
			temp = temp.next;
		}
		System.out.println();
	}
}

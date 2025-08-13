package com.wipro.linear;

public class LinkedList {

	private Node head;
	private Node tail;
	private int length;

	class Node {
		int value;
		Node next;

		public Node(int value) {
			super();
			this.value = value;
		}
	}

	public LinkedList(int value) {
		super();
		Node newNode = new Node(value);
		// System.out.println("Node :" +newNode);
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
		System.out.println("Length  :" + length);
	}

	public void printList() {
		Node temp = head;
		System.out.println("\n");
//		getHead();
//		getTail();
//		getLength();
		System.out.println("Items in list :");
		while (temp != null) {
			System.out.print("--->" + temp.value + " \t");
			temp = temp.next;
		}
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

	public Node findMiddle() {
		if (length == 0) {
			return null;
		}
		Node slow = head;
		Node fast = head;
		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		return slow;
	}

	public Node removeLast() {
		if (length == 0) {
			return null;
		}

		Node temp = head;
		Node pre = head;
		while (temp.next != null) {
			pre = temp;
			temp = temp.next;
		}

		tail = pre;
		tail.next = null;
		length--;

		if (length == 0) {
			head = null;
			tail = null;
		}
		return temp;
	}

	public void prepend(int value) {
		Node newNode = new Node(value);
		if (length == 0) {

			head = newNode;
			tail = newNode;
		} else {
			newNode.next = head;
			head = newNode;
		}
		length++;
	}

	public Node removeFirst() {
		if (length == 0) {
			return null;
		}
		Node temp = head;
		head = head.next;
		temp.next = null;

		length--;
		if (length == 0) {
			head = null;
			tail = null;
		}

		return temp;
	}

	public Node get(int index) {
		if (index < 0 || index >= length) {
			return null;
		}
		Node temp = head;
		for (int i = 0; i < index; i++) {
			temp = temp.next;
		}

		return temp;
	}

	public boolean set(int index, int value) {
		Node temp = get(index);
		if (temp != null) {
			temp.value = value;
			return true;
		}
		return false;
	}

	public boolean insert(int index, int value) {
		if (index < 0 || index >= length) {
			return false;
		}
		if (index == 0) {
			prepend(value);
			return true;
		}
		if (index == length) {
			append(value);
			return true;
		}

		Node newNode = new Node(value);
		Node temp = get(index - 1);
		newNode.next = temp.next;
		temp.next = newNode;
		length++;
		return true;
	}

//	public Node findMiddleElement() {
//		
//		return current;
//	}

	public static void main(String[] args) {
		LinkedList myll = new LinkedList(11);
		//myll.printList();

		myll.append(3);
		myll.append(23);
		myll.append(7);
		myll.append(45);
		//myll.printList();

		
		
		
		System.out.println("middle element:"+myll.findMiddle().value);
		
		
//		System.out.println("Removed " + myll.removeLast().value);
//		myll.printList();
//
//		myll.prepend(1);
//		myll.printList();
//
//		System.out.println("Removed " + myll.removeFirst().value);
//		myll.printList();
//
//		System.out.println("Item at index 1 is" + myll.get(1).value);
//
//		System.out.println("Replace item at index 1 : " + myll.set(1, 33));
//		myll.printList();
//
//		System.out.println("\n Insert between 1 and 2 : " + myll.insert(2, 20));
//		myll.printList();
		
		
	}

}
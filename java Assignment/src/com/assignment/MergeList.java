package com.assignment;

public class MergeList {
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

	public MergeList(int value) {
		super();
		Node newNode = new Node(value);
		head = newNode;
		tail = newNode;
		length = 1;
	}

	public static Node mergeTwoLists(Node l1, Node l2) {
		if (l1 == null)
			return l2;
		if (l2 == null)
			return l1;

		if (l1.value < l2.value) {
			l1.next = mergeTwoLists(l1.next, l2);
			return l1;
		} else {
			l2.next = mergeTwoLists(l1, l2.next);
			return l2;
		}
	}

	public static void main(String[] args) {
		MergeList list1 = new MergeList(1);
		list1.append(3);
		list1.append(5);

		MergeList list2 = new MergeList(2);
		list2.append(4);
		list2.append(6);
		Node mergedHead = mergeTwoLists(list1.head, list2.head);

		Node current = mergedHead;
		while (current != null) {
			System.out.print(" >>" + current.value);
			current = current.next;
		}
		System.out.println();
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
}

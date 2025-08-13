package com.wipro.nonlinear;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinarySearchTree {
	
	public Node root;
	
	
	public static class Node {
		int value;
		Node left;
		Node right;

		public Node(int value) {
			super();
			this.value = value;
		}
	}	
	
	public boolean insert(int value) {
		Node newNode = new Node(value);
		if(root==null) {
		    root = newNode;
		    return true;
		}
		Node temp = root;
		while(true) {
			if(newNode.value == temp.value)
				return false;
			if(newNode.value <temp.value) {
				if(temp.left == null) {
					temp.left = newNode;
					return true;
				}
				temp =temp.left;
			}else {
				if(temp.right == null) {
					temp.right = newNode;
					return true;
				}
				temp =temp.right;
			}
		}
		
	}
	
	public List<Integer> BFS(){
		Node currentNode=root;
		Queue<Node> queue=new LinkedList<>();
		List<Integer> result=new ArrayList();
		queue.add(currentNode);
		
		while(queue.size()>0)
		{
			currentNode=queue.remove();
			result.add(currentNode.value);
			
			if(currentNode.left !=null)
			{
				queue.add(currentNode.left);
			}
			if(currentNode.right !=null)
			{
				queue.add(currentNode.right);
			}
		}
		return result;
	}
	
	
	public List<Integer> DFSPreOrder(){
		List<Integer> result=new ArrayList<>();
		class Traverse{
			public Traverse(Node currentNode) {
				result.add(currentNode.value);
				if(currentNode.left!=null) {
					new Traverse(currentNode.left);
				}
				if(currentNode.right!=null) {
					new Traverse(currentNode.right);
				}
			}
		}
		
		new Traverse(root);
		return result;
	}
	
	public List<Integer> DFSInOrder(){
		List<Integer> result=new ArrayList<>();
		class Traverse{
			public Traverse(Node currentNode) {
				
				if(currentNode.left!=null) {
					new Traverse(currentNode.left);
				}
				result.add(currentNode.value);
				if(currentNode.right!=null) {
					new Traverse(currentNode.right);
				}
			}
		}
		
		new Traverse(root);
		return result;
	}
	
	public List<Integer> DFSPostOrder(){
		List<Integer> result=new ArrayList<>();
		class Traverse{
			public Traverse(Node currentNode) {
				
				if(currentNode.left!=null) {
					new Traverse(currentNode.left);
				}
				
				if(currentNode.right!=null) {
					new Traverse(currentNode.right);
				}
				result.add(currentNode.value);
			}
		}
		
		new Traverse(root);
		return result;
	}
	
	


	public static void main(String[] args) {
		BinarySearchTree bst = new BinarySearchTree();
		System.out.println("Root : " + bst.root);

		bst.insert(47);
		bst.insert(21);
		bst.insert(76);
		bst.insert(18);
		bst.insert(27);
		bst.insert(52);
		bst.insert(82);
		
		System.out.println(bst.root.value);
		
		System.out.println(bst.BFS());
		System.out.println("PreOrder root-left-right :"+bst.DFSPreOrder());
		System.out.println("InOrder left-root-right :"+bst.DFSInOrder());
		System.out.println("PostOrder left-right-root :"+bst.DFSPostOrder());
	}

}
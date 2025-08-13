package com.wipro.sorts;

import java.util.ArrayList;
import java.util.HashMap;

public class Graph 

{
HashMap<String,ArrayList<String>> adjlist=new HashMap <>();
	
	public static void main(String [] args) {
		Graph mygraph=new Graph();
		
		mygraph.addVertex("A");
		mygraph.addVertex("B");
		mygraph.addVertex("C");
		mygraph.printGraph();
		
		mygraph.addEdge("A","B");
		mygraph.printGraph();
		mygraph.addEdge("A","C");
		mygraph.printGraph();
		//mygraph.removeEdge("A","C");
		mygraph.removeVertex("C");
		mygraph.printGraph();
	}
	
	private boolean addEdge(String vertex1,String vertex2) {
		if(adjlist.get(vertex1) !=null && adjlist.get(vertex2) !=null) {
			adjlist.get(vertex1).add(vertex2);
			adjlist.get(vertex2).add(vertex1);
			return true;
		}
		
		return false;
	}
	
	private boolean removeEdge(String vertex1,String vertex2) {
		if(adjlist.get(vertex1) !=null && adjlist.get(vertex2) !=null) {
			adjlist.get(vertex1).remove(vertex2);
			adjlist.get(vertex2).remove(vertex1);
			return true;
		}
		
		return false;
	}
	
	private boolean addVertex(String vertex) {
		if(adjlist.get(vertex)==null) {
			adjlist.put(vertex,new ArrayList<String>());
			return true;
	}
		return false;
}
	
	private boolean removeVertex(String vertex) {
		if(adjlist.containsKey(vertex)) {
			
			for(String nei:adjlist.get(vertex)) {
			adjlist.get(vertex).remove(vertex);}
			
			adjlist.remove(vertex);
			return true;
	}
		return false;
}
	
	
	public void printGraph() {
		System.out.println(adjlist);
	}
}

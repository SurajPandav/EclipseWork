package com.wipro.graphalgo;

import java.util.Arrays;

class UnionFind {
	int[] parent;
	int[] rank;

	UnionFind(int n) {
		parent = new int[n];
		rank = new int[n];
		Arrays.fill(rank, 1);
		for(int i=0; i<n ;i++) {
			parent[i] =i;
		}
		
	}

	int find(int i) {
		if (parent[i] != i) {
			parent[i] = find(parent[i]);
		}
		return parent[i];
	}

	void union(int x, int y) {
		int rootX = find(x);
		int rootY = find(y);

		if (rootX != rootY) {
			if (rank[rootX] < rank[rootY]) { // 1<2
				parent[rootX] = rootY;
			} else if (rank[rootX] > rank[rootY]) {
				parent[rootY] = rootX;
			} else {
				parent[rootY] = rootX;
				rank[rootX]++;

			}

		}

	}

}

class Graph {
	int V, E;
	Edge[] edges;

	class Edge {
		int src, dest;
	}

	Graph(int v, int e) {
		this.V = v;
		this.E = e;
		this.edges = new Edge[E];
		for (int i = 0; i < e; i++) {
			edges[i] = new Edge();
			System.out.println(edges[i].src + "  -- " + edges[i].dest);
		}
	}
	
	public boolean isCycleFound(Graph graph) {
		UnionFind uf = new UnionFind(V);
		for(int i=0; i< E ; ++i) {
			int x = find(uf, graph.edges[i].src);
			int y = find(uf, graph.edges[i].dest);
			
			if(x==y) {
				return true;
			}
			uf.union(x, y);
		}
		return false;
	}

	private int find(UnionFind uf, int i) {
	
		return uf.find(i);
	}
	
}

public class CycleDitect {
	public static void main(String[] args) {
		//int V = 3, E = 3;
		int V = 3, E = 2;
		Graph graph = new Graph(V, E);

		graph.edges[0].src = 0;
		graph.edges[0].dest = 1;

		graph.edges[1].src = 1;
		graph.edges[1].dest = 2;

		//graph.edges[2].src = 0;
		//graph.edges[2].dest = 2;

		System.out.println(graph.V + " -- " + graph.E);
		for (int i = 0; i < E; i++) {

			System.out.println(graph.edges[i].src + "  -- " + graph.edges[i].dest);
		}
		
		
		if(graph.isCycleFound(graph)) {
			System.out.println("Cycle Found");
		}else {
			System.out.println("Cycle Not Found...");
		}

	}
}


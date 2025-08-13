package com.assignment;

import java.util.*;

public class Kruskals {
	static class Edge {
		int from, to, weight;

		Edge(int from, int to, int weight) {
			this.from = from;
			this.to = to;
			this.weight = weight;
		}
	}

	public static List<Edge> kruskal(List<Edge> edges, int n) {
		List<Edge> mst = new ArrayList<>();
		Collections.sort(edges, Comparator.comparingInt(a -> a.weight));
		int[] parent = new int[n];
		Arrays.fill(parent, -1);

		for (Edge edge : edges) {
			int x = find(parent, edge.from);
			int y = find(parent, edge.to);
			if (x != y) {
				mst.add(edge);
				union(parent, x, y);
			}
		}
		return mst;
	}

	public static int find(int[] parent, int i) {
		if (parent[i] == -1) {
			return i;
		}
		return find(parent, parent[i]);
	}

	public static void union(int[] parent, int x, int y) {
		int xRoot = find(parent, x);
		int yRoot = find(parent, y);
		parent[xRoot] = yRoot;
	}

	public static void main(String[] args) {
		int n = 5;
		List<Edge> edges = new ArrayList<>();
		edges.add(new Edge(0, 1, 10));
		edges.add(new Edge(0, 2, 6));
		edges.add(new Edge(0, 3, 5));
		edges.add(new Edge(1, 3, 15));
		edges.add(new Edge(2, 3, 4));
		edges.add(new Edge(2, 4, 8));
		edges.add(new Edge(3, 4, 2));

		List<Edge> mst = kruskal(edges, n);

		System.out.println("Minimum Spanning Tree:");
		for (Edge edge : mst) {
			System.out.println("Edge from " + edge.from + " to " + edge.to + " with weight " + edge.weight);
		}
	}
}
package com.assignment;

import java.util.*;

public class Dijkstra {
	static class Edge {
		int to, weight;

		Edge(int to, int weight) {
			this.to = to;
			this.weight = weight;
		}
	}

	public static int[] dijkstra(List<List<Edge>> graph, int start) {
		int n = graph.size();
		int[] dist = new int[n];
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[start] = 0;

		PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.weight));
		pq.offer(new Edge(start, 0));

		while (!pq.isEmpty()) {
			Edge curr = pq.poll();
			int u = curr.to;
			for (Edge next : graph.get(u)) {
				int v = next.to;
				int newDist = dist[u] + next.weight;
				if (newDist < dist[v]) {
					dist[v] = newDist;
					pq.offer(new Edge(v, newDist));
				}
			}
		}
		return dist;
	}

	public static void main(String[] args) {
		int n = 5;
		List<List<Edge>> graph = new ArrayList<>(n);
		for (int i = 0; i < n; i++) {
			graph.add(new ArrayList<>());
		}

		graph.get(0).add(new Edge(1, 10));
		graph.get(0).add(new Edge(2, 5));
		graph.get(1).add(new Edge(2, 2));
		graph.get(1).add(new Edge(3, 1));
		graph.get(2).add(new Edge(1, 3));
		graph.get(2).add(new Edge(3, 9));
		graph.get(2).add(new Edge(4, 2));
		graph.get(3).add(new Edge(4, 4));

		int startNode = 0;
		int[] shortestPaths = dijkstra(graph, startNode);

		System.out.println("Shortest paths from node " + startNode + ":");
		for (int i = 0; i < shortestPaths.length; i++) {
			System.out.println("Node " + i + ": " + shortestPaths[i]);
		}
	}
}

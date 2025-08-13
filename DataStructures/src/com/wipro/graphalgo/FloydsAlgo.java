package com.wipro.graphalgo;

public class FloydsAlgo {
	static int INF = 9999, V = 4;

	private void floydsAlgo(int[][] graph) {
		int dist[][] = new int[4][4];
		int i, j, k;
		for (i = 0; i < V; i++) {
			for (j = 0; j < V; j++) {
				dist[i][j] = graph[i][j];
				
			}
		}
		for (k = 0; k < V; k++) {
		   for (i = 0; i < V; i++) {
			 for (j = 0; j < V; j++) {
				 if(dist[i][k] + dist[k][j] < dist[i][j]) {
					 dist[i][j] = dist[i][k] + dist[k][j] ;
				 }
			 }
		   }
		}
		printSolution(dist);

	}

	private void printSolution(int[][] dist) {
		  for (int i = 0; i < V; ++i) {
				 for (int j = 0; j < V; ++j) {
					 if(dist[i][j] == INF)
					 {
						 System.out.print("INF ");
					 }else {
						 System.out.print(dist[i][j] + "   ");
					 }
					 
				 }System.out.println();
		  }
		
	}

	public static void main(String[] args) {

		int graph[][] = { { 0, INF, 3, INF }, { 2, 0, INF, INF }, { INF, 7, 0, 1 }, { 6, INF, INF, 0 } };

		FloydsAlgo fa = new FloydsAlgo();
		fa.floydsAlgo(graph);
	}

}
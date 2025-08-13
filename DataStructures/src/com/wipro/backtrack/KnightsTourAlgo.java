package com.wipro.backtrack;

public class KnightsTourAlgo {
	// Possible moves of a Knight
	int[] pathRow = { 2, 2, 1, 1, -1, -1, -2, -2 };
	int[] pathCol = { -1, 1, -2, 2, -2, 2, -1, 1 };

	public static void main(String[] args) {
		KnightsTourAlgo knightTour = new KnightsTourAlgo();
		int[][] visited = new int[8][8];
		visited[0][0] = 1;

		if (!(knightTour.findKnightTour(visited, 0, 0, 1))) {
			System.out.println("Soultion Not Available :(");
		}
	}

	private boolean findKnightTour(int[][] visited, int row, int col, int move) {
		if (move == 64) {
			for (int i = 0; i < 8; i++) {
				for (int j = 0; j < 8; j++) {
					System.out.printf("%2d ",visited[i][j]);
				}
				System.out.println();
			}
			return true;
		} else {
			for (int index = 0; index < pathRow.length; index++) {
				int rowNew = row + pathRow[index];
				int colNew = col + pathCol[index];
				// Try all the moves from current coordinate
				if (ifValidMove(visited, rowNew, colNew)) {
					// apply the move
					move++;
					visited[rowNew][colNew] = move;
					if (findKnightTour(visited, rowNew, colNew, move)) {
						return true;
					}
					// backtrack the move
					move--;
					visited[rowNew][colNew] = 0;

				}
				
			}
		}

		return false;
	}

	private boolean ifValidMove(int[][] visited, int rowNew, int colNew) {
		if (rowNew >= 0 && rowNew < 8 && colNew >= 0 && colNew < 8 && visited[rowNew][colNew] == 0) {
			return true;
		}
		return false;
	}

}

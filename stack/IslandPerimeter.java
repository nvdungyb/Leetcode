package pratice.stack;

import java.util.Stack;

// https://leetcode.com/problems/island-perimeter/submissions/1648077155/
public class IslandPerimeter {
	public static void main(String[] args) {
		int[][] matrix = { { 0, 1, 0, 0 }, { 1, 1, 1, 0 }, { 0, 1, 0, 0 }, { 1, 1, 0, 0 } };

		int islandPerimeter = findPerimeter(matrix);
		System.out.println("Perimeter of island is : " + islandPerimeter);
	}

	private static int findPerimeter(int[][] matrix) {
		// TODO Auto-generated method stub
		int[] isLandIdx = findIsland(matrix);

		int[] result = findResult(matrix, isLandIdx[0], isLandIdx[1]);
		int cell = result[0];
		int commonEdge = result[1];

		return 4 * cell - commonEdge;
	}

	private static int[] findIsland(int[][] matrix) {
		// TODO Auto-generated method stub
		int n = matrix.length;
		int m = matrix[0].length;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (matrix[i][j] == 1)
					return new int[] { i, j };
			}
		}
		return new int[] { 0, 0 };
	}

	private static int[] findResult(int[][] matrix, int x, int y) {
		// TODO Auto-generated method stub
		int n = matrix.length;
		int m = matrix[0].length;
		boolean[][] isVisisted = new boolean[n][m];
		int[][] step = new int[][] { { 0, -1 }, { 1, 0 }, { 0, 1 }, { -1, 0 } };

		Stack<Pair> st = new Stack<>();
		st.add(new Pair(x, y));
		isVisisted[x][y] = true;

		int cell = 1;
		int edge = 0;
		while (!st.isEmpty()) {
			Pair top = st.pop();

			for (int i = 0; i < 4; i++) {
				int x_new = top.getFirst() + step[i][0];
				int y_new = top.getSecond() + step[i][1];

				if (x_new >= 0 && x_new < n && y_new >= 0 && y_new < m && matrix[x_new][y_new] == 1) {
					if (!isVisisted[x_new][y_new]) {
						st.add(new Pair(x_new, y_new));
						isVisisted[x_new][y_new] = true;
						cell++;
					}
					edge++;
				}
			}
		}

		return new int[] { cell, edge };
	}

	public static class Pair {
		int first, second;

		Pair(int first, int second) {
			this.first = first;
			this.second = second;
		}

		public int getFirst() {
			return this.first;
		}

		public int getSecond() {
			return this.second;
		}
	}
}

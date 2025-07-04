package pratice.arrays;

import java.util.Stack;

// https://leetcode.com/problems/max-area-of-island/
public class Max_Area_of_Island {
	public static void main(String[] args) {
		int[][] arr = new int[][] { { 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0 },
				{ 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0 }, { 0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0 },
				{ 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0 }, { 0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0 },
				{ 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0 }, { 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0 },
				{ 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0 } };

		int result = findMaxAreaDfs(arr);
		System.out.println(String.format("The max area of island is : %d", result));
	}

	private static int findMaxArea(int[][] arr) {
		// TODO Auto-generated method stub

		int n = arr.length;
		int m = arr[0].length;
		boolean[][] isVisited = new boolean[n][m];
		int[][] step = new int[][] { { 0, -1 }, { 1, 0 }, { 0, 1 }, { -1, 0 } };

		int result = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (!isVisited[i][j] && arr[i][j] == 1) {
					result = Math.max(result, findArea(arr, isVisited, step, i, j));
				}
			}
		}

		return result;
	}

	private static int findArea(int[][] arr, boolean[][] isVisited, int[][] step, int x, int y) {
		// TODO Auto-generated method stub
		int area = 0;
		isVisited[x][y] = true;
		int n = arr.length;
		int m = arr[0].length;
		for (int i = 0; i < step.length; i++) {
			int x_new = x + step[i][0];
			int y_new = y + step[i][1];

			if (x_new >= 0 && x_new < n && y_new >= 0 && y_new < m && !isVisited[x_new][y_new]
					&& arr[x_new][y_new] == 1) {
				area += findArea(arr, isVisited, step, x_new, y_new);
			}
		}

		return area + 1;
	}

	// TODO: how to use DFS to resolve this problem!
	public static int findMaxAreaDfs(int[][] arr) {
		int result = 0;
		int n = arr.length;
		int m = arr[0].length;
		boolean[][] isVisited = new boolean[n][m];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (!isVisited[i][j] && arr[i][j] == 1) {
					result = Math.max(result, dfs(arr, isVisited, i, j));
				}
			}
		}

		return result;
	}

	private static int dfs(int[][] arr, boolean[][] isVisited, int i, int j) {
		// TODO Auto-generated method stub
		int area = 1;
		int n = arr.length;
		int m = arr[0].length;
		isVisited[i][j] = true;
		int[][] step = new int[][] { { 0, -1 }, { 1, 0 }, { 0, 1 }, { -1, 0 } };
		Stack<Pair> st = new Stack<>();
		st.push(new Pair(i, j));

		while (!st.isEmpty()) {
			Pair top = st.pop();

			for (int s = 0; s < 4; s++) {
				int x = top.getFirst() + step[s][0];
				int y = top.getSecond() + step[s][1];

				if (x >= 0 && x < n && y >= 0 && y < m && !isVisited[x][y] && arr[x][y] == 1) {
					st.add(new Pair(x, y));
					isVisited[x][y] = true;
					area++;
				}
			}

		}

		return area;
	}

	public static class Pair {
		private int first, second;

		public Pair(int first, int second) {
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

package pratice.graph;

// https://leetcode.com/problems/longest-increasing-path-in-a-matrix/description/?envType=problem-list-v2&envId=graph
public class LongestIncreasingPath {
	public int longestIncreasingPath(int[][] matrix) {
		int n = matrix.length;
		int m = matrix[0].length;
		int[][] step = new int[][] { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };
		int[][] maxLen = new int[n][m];

		int result = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				result = Math.max(result, dfs(matrix, step, maxLen, n, m, i, j));
			}
		}

		return result;
	}

	public int dfs(int[][] matrix, int[][] step, int[][] maxLen, int n, int m, int i, int j) {
		int pathLen = 0;
		for (int[] st : step) {
			int x = i + st[0];
			int y = j + st[1];
			if (x >= 0 && x < n && y >= 0 && y < m && matrix[x][y] > matrix[i][j]) {
				if (maxLen[x][y] == 0)
					pathLen = Math.max(pathLen, dfs(matrix, step, maxLen, n, m, x, y));
				else
					pathLen = Math.max(pathLen, maxLen[x][y]);
			}
		}

		maxLen[i][j] = pathLen + 1;

		return maxLen[i][j];
	}
}

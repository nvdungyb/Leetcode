package pratice.dfs;

public class SubIsLand {
	public int countSubIslands(int[][] grid1, int[][] grid2) {
		int n = grid1.length;
		int m = grid1[0].length;

		boolean[][] isVisited = new boolean[n][m];
		int[][] step = new int[][] { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };
		int result = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (grid1[i][j] == grid2[i][j] && grid2[i][j] == 1 && !isVisited[i][j]) {
					if (dfs(i, j, grid1, grid2, step, isVisited))
						result++;
				}
			}
		}

		return result;
	}

	public boolean dfs(int x, int y, int[][] grid1, int[][] grid2, int[][] step, boolean[][] isVisited) {
		int n = grid1.length;
		int m = grid1[0].length;
		boolean ans = true;

		isVisited[x][y] = true;
		for (int i = 0; i < step.length; i++) {
			int x_new = x + step[i][0];
			int y_new = y + step[i][1];

			if (x_new >= 0 && x_new < n && y_new >= 0 && y_new < m && grid2[x_new][y_new] == 1
					&& !isVisited[x_new][y_new]) {

				if (!dfs(x_new, y_new, grid1, grid2, step, isVisited) || grid1[x_new][y_new] == 0)
					ans = false;
			}
		}

		return ans;
	}
}

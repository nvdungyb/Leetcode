package pratice.dfs;

public class CountServers {
	public int countServers(int[][] grid) {
		int n = grid.length;
		int m = grid[0].length;

		int result = 0;
		boolean[][] isVisited = new boolean[n][m];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (grid[i][j] == 1 && !isVisited[i][j]) {
					int ans = dfs(i, j, grid, isVisited);
					if (ans != 0)
						result += ans + 1;
				}
			}
		}

		return result;
	}

	public int dfs(int x, int y, int[][] grid, boolean[][] isVisited) {
		int n = grid.length;
		int m = grid[0].length;
		isVisited[x][y] = true;

		int res = 0;
		for (int i = 0; i < m; i++) {
			if (grid[x][i] == 1 && !isVisited[x][i])
				res += dfs(x, i, grid, isVisited) + 1;
		}

		for (int i = 0; i < n; i++) {
			if (grid[i][y] == 1 && !isVisited[i][y])
				res += dfs(i, y, grid, isVisited) + 1;
		}

		return res;
	}
}

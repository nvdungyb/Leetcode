package pratice.dfs;

// https://leetcode.com/problems/detect-cycles-in-2d-grid/
public class DetectCycleIn2DGrid {
	public boolean isCyclesExists(char[][] grid) {
		int n = grid.length;
		int m = grid[0].length;

		boolean[][] isVisited = new boolean[n][m];
		int[][] step = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (!isVisited[i][j]) {
					isVisited[i][j] = true;
					if (dfs(grid, isVisited, step, new Pair(i, j), new Pair(-1, -1)))
						return true;
				}
			}
		}

		return false;
	}

	public boolean dfs(char[][] grid, boolean[][] isVisited, int[][] step, Pair currCell, Pair prevCell) {
		int n = grid.length;
		int m = grid[0].length;

		for (int i = 0; i < step.length; i++) {
			int x = currCell.first + step[i][0];
			int y = currCell.second + step[i][1];

			if (x >= 0 && x < n && y >= 0 && y < m && grid[x][y] == grid[currCell.first][currCell.second]) {
				if (!(x == prevCell.first && y == prevCell.second) && isVisited[x][y])
					return true;

				if (!isVisited[x][y]) {
					isVisited[x][y] = true;
					if (dfs(grid, isVisited, step, new Pair(x, y), currCell))
						return true;
				}
			}
		}

		return false;
	}

	class Pair {
		int first, second;

		Pair(int first, int second) {
			this.first = first;
			this.second = second;
		}
	}
}

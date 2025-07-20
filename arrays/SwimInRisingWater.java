package pratice.arrays;

// https://leetcode.com/problems/swim-in-rising-water/description/?envType=problem-list-v2&envId=depth-first-search
public class SwimInRisingWater {
	public int swimInWater(int[][] grid) {
		int maxVal = findMaxVal(grid);

		int l = grid[0][0];
		int r = maxVal;
		int result = 0;
		int[][] step = new int[][] { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };
		while (l <= r) {
			int mid = (l + r) / 2;
			int n = grid.length;
			int m = grid[0].length;
			boolean[][] isVisited = new boolean[n][m];
			if (dfs(grid, step, isVisited, mid, n, m, 0, 0)) {
				result = mid;
				r = mid - 1;
			} else {
				l = mid + 1;
			}
		}

		return result;
	}

	public boolean dfs(int[][] grid, int[][] step, boolean[][] isVisited, int height, int n, int m, int i, int j) {
		isVisited[i][j] = true;

		if (i == n - 1 && j == m - 1)
			return true;

		for (int[] st : step) {
			int x = i + st[0];
			int y = j + st[1];
			if (x >= 0 && x < n && y >= 0 && y < m && !isVisited[x][y] && height >= grid[x][y]) {
				if (dfs(grid, step, isVisited, height, n, m, x, y))
					return true;
			}
		}

		return false;
	}

	public int findMaxVal(int[][] grid) {
		int result = 0;
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[0].length; j++) {
				result = Math.max(result, grid[i][j]);
			}
		}

		return result;
	}
}

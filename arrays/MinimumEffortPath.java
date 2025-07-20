package pratice.arrays;

// https://leetcode.com/problems/path-with-minimum-effort/description/
public class MinimumEffortPath {
	public int minimumEffortPath(int[][] heights) {
		int maxDiff = findMaxDiff(heights);

		int result = Integer.MAX_VALUE;
		int l = 0;
		int r = maxDiff;
		int[][] step = new int[][] { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };
		while (l <= r) {
			int mid = (l + r) / 2;
			int n = heights.length;
			int m = heights[0].length;
			boolean[][] isVisited = new boolean[n][m];

			if (dfs(heights, step, isVisited, n, m, mid, 0, 0)) {
				result = mid;
				r = mid - 1;
			} else {
				l = mid + 1;
			}
		}

		return result;
	}

	public boolean dfs(int[][] arr, int[][] step, boolean[][] isVisited, int n, int m, int height, int i, int j) {
		if (i == n - 1 && j == m - 1)
			return true;

		isVisited[i][j] = true;
		for (int[] st : step) {
			int x = i + st[0];
			int y = j + st[1];
			if (x >= 0 && x < n && y >= 0 && y < m && !isVisited[x][y] && Math.abs(arr[i][j] - arr[x][y]) <= height) {
				if (dfs(arr, step, isVisited, n, m, height, x, y))
					return true;
			}
		}

		return false;
	}

	public int findMaxDiff(int[][] arr) {
		int minVal = 0;
		int maxVal = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				minVal = Math.min(minVal, arr[i][j]);
				maxVal = Math.max(maxVal, arr[i][j]);
			}
		}

		return maxVal - minVal;
	}
}

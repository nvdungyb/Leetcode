package pratice.dfs;

// https://leetcode.com/problems/surrounded-regions/description/
public class SurroundedRegions {
	public void solve(char[][] board) {
		int n = board.length;
		int m = board[0].length;

		boolean[][] isVisited = new boolean[n][m];
		int[][] step = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (i == 0 || i == n - 1 || j == 0 || j == m - 1) {
					if (board[i][j] == 'O')
						dfs(board, i, j, isVisited, step);
				}
			}
		}

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (board[i][j] == 'O' && !isVisited[i][j])
					board[i][j] = 'X';
			}
		}
	}

	public void dfs(char[][] board, int x, int y, boolean[][] isVisited, int[][] step) {
		int n = board.length;
		int m = board[0].length;

		isVisited[x][y] = true;
		for (int i = 0; i < step.length; i++) {
			int x_new = x + step[i][0];
			int y_new = y + step[i][1];

			if (x_new >= 0 && x_new < n && y_new >= 0 && y_new < m && !isVisited[x_new][y_new]
					&& board[x_new][y_new] == 'O') {
				dfs(board, x_new, y_new, isVisited, step);
			}
		}
	}
}

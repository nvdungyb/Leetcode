package pratice.dfs;

public class WordSearch {
	public boolean exist(char[][] board, String word) {
		int n = board.length;
		int m = board[0].length;

		boolean[][] isVisited = new boolean[n][m];
		int[][] step = new int[][] { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (board[i][j] == word.charAt(0)) {
					if (dfs(board, step, isVisited, word, i, j, 1))
						return true;
				}
			}
		}

		return false;
	}

	public boolean dfs(char[][] board, int[][] step, boolean[][] isVisited, String word, int x, int y, int idx) {
		int n = board.length;
		int m = board[0].length;

		if (idx == word.length())
			return true;

		isVisited[x][y] = true;
		for (int i = 0; i < step.length; i++) {
			int x_new = x + step[i][0];
			int y_new = y + step[i][1];

			if (x_new >= 0 && x_new < n && y_new >= 0 && y_new < m && !isVisited[x_new][y_new]
					&& board[x_new][y_new] == word.charAt(idx)) {
				if (dfs(board, step, isVisited, word, x_new, y_new, idx + 1))
					return true;
			}
		}
		isVisited[x][y] = false;

		return false;
	}
}

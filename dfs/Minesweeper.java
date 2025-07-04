package pratice.dfs;

// https://leetcode.com/problems/minesweeper/description/?envType=problem-list-v2&envId=depth-first-search
public class Minesweeper {
	public char[][] updateBoard(char[][] board, int[] click) {
		int[][] step = new int[][] { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 }, { -1, 1 }, { 1, -1 }, { 1, 1 },
				{ -1, -1 } };

		if (board[click[0]][click[1]] == 'M') {
			board[click[0]][click[1]] = 'X';
			return board;
		}

		dfs(board, step, click[0], click[1]);

		return board;
	}

	public void dfs(char[][] board, int[][] step, int x, int y) {
		int n = board.length;
		int m = board[0].length;

		int countMine = 0;
		for (int[] arr : step) {
			int newX = x + arr[0];
			int newY = y + arr[1];

			if (newX >= 0 && newX < n && newY >= 0 && newY < m && board[newX][newY] == 'M')
				countMine++;
		}

		if (countMine == 0) {
			board[x][y] = 'B';
			for (int[] arr : step) {
				int newX = x + arr[0];
				int newY = y + arr[1];

				if (newX >= 0 && newX < n && newY >= 0 && newY < m && board[newX][newY] == 'E')
					dfs(board, step, newX, newY);
			}
		} else
			board[x][y] = (char) (countMine + '0');
	}
}

package pratice.arrays;

// https://leetcode.com/problems/valid-sudoku/description/?envType=problem-list-v2&envId=array
public class ValidSudocu {
	public boolean isValidSudoku(char[][] board) {
		int[][] rows = new int[9][10];
		int[][] columns = new int[9][10];
		int[][] subBox = new int[11][10];

		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				if (board[i][j] != '.') {
					rows[i][board[i][j] - '0']++;
					columns[j][board[i][j] - '0']++;
					subBox[(i / 3) + (j / 3) * 4][board[i][j] - '0']++;

					if (rows[i][board[i][j] - '0'] == 2 || columns[j][board[i][j] - '0'] == 2
							|| subBox[(i / 3) + (j / 3) * 4][board[i][j] - '0'] == 2) {
						return false;
					}
				}
			}
		}

		return true;
	}
}

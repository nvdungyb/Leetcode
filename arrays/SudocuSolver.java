package pratice.arrays;

// https://leetcode.com/problems/sudoku-solver/description/?envType=problem-list-v2&envId=array
public class SudocuSolver {
	public void solveSudoku(char[][] board) {
		int[][] rows = new int[10][10];
		int[][] columns = new int[10][10];
		int[][] subBox = new int[11][10];

		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				if (board[i][j] != '.') {
					rows[i][board[i][j] - '0']++;
					columns[j][board[i][j] - '0']++;
					subBox[(i / 3) + (j / 3) * 4][board[i][j] - '0']++;
				}
			}
		}

		findResult(board, rows, columns, subBox);
	}

	public boolean findResult(char[][] board, int[][] rows, int[][] columns, int[][] subBox) {
		for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				if (board[i][j] == '.') {
					for (int v = 1; v <= 9; v++) {
						if (subBox[(i / 3) + (j / 3) * 4][v] == 0 && rows[i][v] == 0 && columns[j][v] == 0) {
							subBox[(i / 3) + (j / 3) * 4][v] = 1;
							rows[i][v] = 1;
							columns[j][v] = 1;
							board[i][j] = (char) (v + '0');
							if (findResult(board, rows, columns, subBox))
								return true;
							board[i][j] = '.';
							subBox[(i / 3) + (j / 3) * 4][v] = 0;
							rows[i][v] = 0;
							columns[j][v] = 0;
						}
					}

					return false;
				}
			}
		}

		return true;
	}
}

package arrays;

import java.util.HashMap;
import java.util.Map;

// https://leetcode.com/problems/check-knight-tour-configuration/description/
public class CheckKnightTour {
	int[][] jump = new int[][] { { 2, 1 }, { 1, 2 }, { 2, -1 }, { -2, 1 }, { 1, -2 }, { -1, 2 }, { -2, -1 },
			{ -1, -2 } };

	public boolean checkValidGrid(int[][] grid) {
		int n = grid.length;
		int m = grid[0].length;

		Map<Integer, int[]> map = new HashMap<>();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				map.put(grid[i][j], new int[] { i, j });
			}
		}

		int curr_x = 0;
		int curr_y = 0;
		int[] startIdx = map.get(0);
		if (curr_x != startIdx[0] || curr_y != startIdx[1])
			return false;

		int step = 1;
		while (true) {
			int[] idx = map.get(step);

			if (!isValidStep(curr_x, curr_y, idx))
				return false;

			curr_x = idx[0];
			curr_y = idx[1];

			step++;
			if (step == n * m)
				break;
		}
		return true;
	}

	public boolean isValidStep(int x, int y, int[] idx) {
		for (int i = 0; i < 8; i++) {
			if (x == (jump[i][0] + idx[0]) && y == (jump[i][1] + idx[1]))
				return true;
		}

		return false;
	}
}

package pratice.bfs;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/rotting-oranges/description/
public class RottingOranges {
	public int orangesRotting(int[][] grid) {
		int n = grid.length;
		int m = grid[0].length;

		Queue<Pair> que = new LinkedList<>();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (grid[i][j] == 2)
					que.add(new Pair(i, j));
			}
		}

		int[][] step = new int[][] { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };
		int minStep = 0;
		while (!que.isEmpty()) {
			minStep++;

			int size = que.size();
			for (int i = 0; i < size; i++) {
				Pair top = que.poll();
				int x = top.x;
				int y = top.y;

				for (int j = 0; j < step.length; j++) {
					int x_new = x + step[j][0];
					int y_new = y + step[j][1];

					if (x_new >= 0 && x_new < n && y_new >= 0 && y_new < m && grid[x_new][y_new] == 1) {
						grid[x_new][y_new] = 2;
						que.add(new Pair(x_new, y_new));
					}
				}
			}
		}

		if (existFreshOrange(grid))
			return -1;

		if (minStep == 0)
			return 0;

		return minStep - 1;
	}

	public boolean existFreshOrange(int[][] grid) {
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[0].length; j++) {
				if (grid[i][j] == 1)
					return true;
			}
		}
		return false;
	}

	class Pair {
		int x;
		int y;

		Pair(int x, int y) {
			this.x = x;
			this.y = y;
		}
	}

}

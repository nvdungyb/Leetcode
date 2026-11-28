package bfs;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/as-far-from-land-as-possible/submissions/1788073873/?envType=problem-list-v2&envId=breadth-first-search
public class MaxDistance {
	public int maxDistance(int[][] grid) {
		int n = grid.length;
		int m = grid[0].length;

		boolean[][] isVisited = new boolean[n][m];
		Queue<Pair> que = new LinkedList<>();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (grid[i][j] == 1) {
					que.add(new Pair(i, j, 0));
					isVisited[i][j] = true;
				}
			}
		}

		int queSize = que.size();
		if (queSize == 0 || queSize == n * m)
			return -1;

		int[][] maxDist = new int[n][m];
		int[][] step = new int[][] { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };

		while (!que.isEmpty()) {
			Pair top = que.poll();
			for (int[] st : step) {
				int x = top.x + st[0];
				int y = top.y + st[1];
				if (x >= 0 && x < n && y >= 0 && y < m && !isVisited[x][y] && grid[x][y] == 0) {
					que.add(new Pair(x, y, top.dist + 1));
					maxDist[x][y] = top.dist + 1;
					isVisited[x][y] = true;
				}
			}
		}

		int result = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				result = Integer.max(result, maxDist[i][j]);
			}
		}

		return result;
	}

	class Pair {
		int x, y, dist;

		Pair(int x, int y, int dist) {
			this.x = x;
			this.y = y;
			this.dist = dist;
		}
	}
}

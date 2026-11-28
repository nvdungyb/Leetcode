package bfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// https://leetcode.com/problems/pacific-atlantic-water-flow/description/?envType=problem-list-v2&envId=breadth-first-search
public class PacificAtlanticWaterFlow {
	public List<List<Integer>> pacificAtlantic(int[][] heights) {
		List<List<Integer>> result = new ArrayList<>();

		return findResult(heights, result);
	}

	public List<List<Integer>> findResult(int[][] heights, List<List<Integer>> result) {
		int n = heights.length;
		int m = heights[0].length;

		boolean[][] fromPacific = new boolean[n][m];
		boolean[][] fromAtlantic = new boolean[n][m];
		int[][] steps = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

		for (int j = 0; j < m; j++) {
			bfs(heights, fromPacific, steps, 0, j);
			bfs(heights, fromAtlantic, steps, n - 1, j);
		}

		for (int i = 0; i < n; i++) {
			bfs(heights, fromPacific, steps, i, 0);
			bfs(heights, fromAtlantic, steps, i, m - 1);
		}

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (fromPacific[i][j] && fromAtlantic[i][j])
					result.add(List.of(i, j));
			}
		}

		return result;
	}

	public void bfs(int[][] heights, boolean[][] fromOcean, int[][] steps, int x, int y) {
		int n = heights.length;
		int m = heights[0].length;

		Queue<int[]> que = new LinkedList<>();
		que.add(new int[] { x, y });
		fromOcean[x][y] = true;

		while (!que.isEmpty()) {
			int[] top = que.poll();

			for (int[] step : steps) {
				int pos_x = top[0] + step[0];
				int pos_y = top[1] + step[1];

				if (pos_x >= 0 && pos_x < n && pos_y >= 0 && pos_y < m
						&& heights[pos_x][pos_y] >= heights[top[0]][top[1]] 
								&& !fromOcean[pos_x][pos_y]) {
					que.add(new int[] { pos_x, pos_y });
					fromOcean[pos_x][pos_y] = true;
				}
			}
		}
	}
}

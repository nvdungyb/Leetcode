package bfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// https://leetcode.com/problems/shortest-bridge/?envType=problem-list-v2&envId=depth-first-search
public class SortestBridge {
	public static int shortestBridge(int[][] grid) {
		int n = grid.length;
		int[][] step = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
		int[] start = findStart(grid, n);

		boolean[][] isVisited = new boolean[n][n];
		List<int[]> points = bfs(grid, step, start, isVisited, n);

		int[][] dist = new int[n + 1][n + 1];
		for (int[] dis : dist)
			Arrays.fill(dis, Integer.MAX_VALUE);

		int result = Integer.MAX_VALUE;
		for (int[] point : points) {
			result = Math.min(result, resolve(grid, dist, isVisited, step, n, new int[] { point[0], point[1], 1 }));
		}

		return result;
	}

	public static int resolve(int[][] grid, int[][] dist, boolean[][] isVisited, int[][] step, int n, int[] idx) {
		dist[idx[0]][idx[1]] = idx[2];
		Queue<int[]> que = new LinkedList<>();
		que.add(new int[] { idx[0], idx[1], idx[2] });

		while (!que.isEmpty()) {
			int[] top = que.poll();
			int i = top[0];
			int j = top[1];

			for (int[] st : step) {
				int x = i + st[0];
				int y = j + st[1];
				if (x >= 0 && x < n && y >= 0 && y < n && !isVisited[x][y] && (top[2] + 1) < dist[x][y]) {
					if (grid[x][y] == 0) {
						dist[x][y] = top[2] + 1;
						que.add(new int[] { x, y, top[2] + 1 });
					} else {
						return dist[i][j];
					}
				}
			}
		}

		return Integer.MAX_VALUE;
	}

	public static List<int[]> bfs(int[][] grid, int[][] step, int[] start, boolean[][] isVisited, int n) {
		List<int[]> result = new ArrayList<>();

		Queue<int[]> que = new LinkedList<>();
		que.add(start);
		isVisited[start[0]][start[1]] = true;
		while (!que.isEmpty()) {
			int[] top = que.poll();
			for (int[] st : step) {
				int x = top[0] + st[0];
				int y = top[1] + st[1];
				if (x >= 0 && x < n && y >= 0 && y < n) {
					if (grid[x][y] == 1) {
						if (!isVisited[x][y])
							que.add(new int[] { x, y });
					} else {
						result.add(new int[] { x, y });
					}
					isVisited[x][y] = true;
				}
			}
		}
		return result;
	}

	public static int[] findStart(int[][] grid, int n) {
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (grid[i][j] == 1)
					return new int[] { i, j };
			}
		}
		return new int[] { 0, 0, 0 };
	}

	public static void main(String[] args) {
		int[][] matrix = new int[][] { { 0, 1, 0 }, { 0, 0, 0 }, { 0, 0, 1 } };
		System.out.println(shortestBridge(matrix));
	}
}

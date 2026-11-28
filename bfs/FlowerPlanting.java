package bfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

// https://leetcode.com/problems/flower-planting-with-no-adjacent/description/?envType=problem-list-v2&envId=breadth-first-search
public class FlowerPlanting {
	public int[] gardenNoAdj(int n, int[][] paths) {
		Map<Integer, List<Integer>> map = new HashMap<>();
		for (int[] path : paths) {
			map.computeIfAbsent(path[0], ls -> new ArrayList<>()).add(path[1]);
			map.computeIfAbsent(path[1], ls -> new ArrayList<>()).add(path[0]);
		}

		boolean[] isVisited = new boolean[n + 1];
		int[] color = new int[n + 1];
		int colorSize = 4;
		for (int i = 1; i <= n; i++) {
			if (!isVisited[i]) {
				color[i] = 1;
				bfs(map, isVisited, color, colorSize, i);
			}
		}

		return Arrays.copyOfRange(color, 1, n + 1);
	}

	private void bfs(Map<Integer, List<Integer>> map, boolean[] isVisited, int[] color, int colorSize, int u) {
		Queue<Integer> que = new LinkedList<>();
		que.add(u);
		isVisited[u] = true;

		while (!que.isEmpty()) {
			int top = que.poll();
			List<Integer> adjList = map.getOrDefault(top, List.of());

			for (int adj : adjList) {
				if (!isVisited[adj]) {
					boolean[] colored = new boolean[colorSize + 1];
					colored[color[top]] = true;
					for (int v : map.getOrDefault(adj, List.of())) {
						colored[color[v]] = true;
					}

					for (int i = 1; i <= colorSize; i++) {
						if (!colored[i]) {
							colored[i] = true;
							color[adj] = i;
							isVisited[adj] = true;
							que.add(adj);
							break;
						}
					}
				}
			}
		}
	}

	public int[] gardenNoAdj_bitmap(int n, int[][] paths) {
		List<List<Integer>> graph = new ArrayList<>();
		for (int i = 0; i < n; ++i)
			graph.add(new ArrayList<Integer>());
		for (int i = 0; i < paths.length; ++i) {
			graph.get(paths[i][0] - 1).add(paths[i][1] - 1);
			graph.get(paths[i][1] - 1).add(paths[i][0] - 1);

		}

		int[] flowers = new int[n];

		for (int i = 0; i < n; ++i) {
			int flower = 0;
			for (Integer j : graph.get(i))
				flower |= (1 << flowers[j]);
			for (int c = 1; c <= 4 && flowers[i] == 0; ++c)
				if ((flower & (1 << c)) == 0)
					flowers[i] = c;
		}
		return flowers;
	}
}

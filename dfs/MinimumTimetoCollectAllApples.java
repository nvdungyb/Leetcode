package dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/minimum-time-to-collect-all-apples-in-a-tree/description/?envType=problem-list-v2&envId=breadth-first-search
public class MinimumTimetoCollectAllApples {
	public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
		Map<Integer, List<Integer>> adj = new HashMap<>();
		for (int[] edge : edges) {
			adj.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
			adj.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
		}

		boolean[] isVisited = new boolean[n];
		return dfs(adj, isVisited, hasApple, 0);
	}

	public int dfs(Map<Integer, List<Integer>> adj, boolean[] isVisited, List<Boolean> hasApple, int u) {
		isVisited[u] = true;
		int step = 0;
		for (int v : adj.getOrDefault(u, List.of())) {
			if (!isVisited[v]) {
				int found = dfs(adj, isVisited, hasApple, v);
				if (found > 0 || hasApple.get(v)) // hasApple.get(v) is for the leaft node
					step += found + 2;
			}
		}

		return step;
	}
}

package dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// https://leetcode.com/problems/most-profitable-path-in-a-tree/description/?envType=problem-list-v2&envId=breadth-first-search
public class Most_Profitable_Path_in_Tree {
	public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
		// 1. find bob path, store the bob path in the set (contain the node bob need to
		// go) and Map (contain the node and the index of this node)

		// 2. bfs from the 0 node from the leaf node
		// a) from the node at level n:
		// if bob path contain this node and idx < n => bob visited this node before =>
		// (no reward for alice)
		// idx == n => bob and alice share bill
		// idx > n => alice get full amount

		Map<Integer, List<Integer>> adj = new HashMap<>();
		for (int[] edge : edges) {
			adj.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
			adj.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
		}

		Set<Integer> st = new HashSet<>();
		int n = amount.length;
		Map<Integer, Integer> bobPathIdx = findBobPath(n, bob, adj);

		for (int key : bobPathIdx.keySet()) {
			st.add(key);
		}

		boolean[] isVisited = new boolean[n];
		int mostProfit = findProfit(adj, st, isVisited, bobPathIdx, amount, 0, 0);

		return mostProfit;
	}

	private int findProfit(Map<Integer, List<Integer>> adj, Set<Integer> st, boolean[] isVisited,
			Map<Integer, Integer> pathIdx, int[] amount, int level, int u) {
		isVisited[u] = true;
		int profit = amount[u];

		if (st.contains(u)) {
			int bobIdx = pathIdx.get(u);
			if (level < bobIdx) {
				profit = amount[u];
			} else if (level > bobIdx) {
				profit = 0;
			} else {
				profit = amount[u] / 2;
			}
		}

		int childMaxProfit = Integer.MIN_VALUE;
		boolean isLeaf = true;
		for (int v : adj.getOrDefault(u, List.of())) {
			if (!isVisited[v]) {
				int childProfit = findProfit(adj, st, isVisited, pathIdx, amount, level + 1, v);
				childMaxProfit = Integer.max(childMaxProfit, childProfit);
				isLeaf = false;
			}
		}

		if (isLeaf)
			return profit;
		return profit + childMaxProfit;
	}

	private Map<Integer, Integer> findBobPath(int n, int bob, Map<Integer, List<Integer>> adj) {
		int[] parent = new int[n];
		parent[0] = -1;
		dfs(adj, 0, parent);

		List<Integer> path = findPath(parent, bob);

		Map<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < path.size(); i++) {
			map.put(path.get(i), i);
		}

		return map;
	}

	private void dfs(Map<Integer, List<Integer>> adj, int u, int[] parent) {
		for (int v : adj.getOrDefault(u, List.of())) {
			if (v != parent[u]) {
				parent[v] = u;
				dfs(adj, v, parent);
			}
		}
	}

	private List<Integer> findPath(int[] parent, int u) {
		List<Integer> path = new ArrayList<>();
		while (u != -1) {
			path.add(u);
			u = parent[u];
		}
		return path;
	}
}

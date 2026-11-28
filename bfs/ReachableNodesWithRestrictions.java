package bfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

// https://leetcode.com/problems/reachable-nodes-with-restrictions/description/?envType=problem-list-v2&envId=breadth-first-search
public class ReachableNodesWithRestrictions {
	public int reachableNodes(int n, int[][] edges, int[] restricted) {
		Map<Integer, List<Integer>> adj = new HashMap<>();
		for (int[] edge : edges) {
			int u = edge[0];
			int v = edge[1];
			adj.computeIfAbsent(u, ls -> new ArrayList<>()).add(v);
			adj.computeIfAbsent(v, ls -> new ArrayList<>()).add(u);
		}

		boolean[] isVisited = new boolean[n];
		for (int ver : restricted) {
			isVisited[ver] = true;
		}

		int result = 0;
		Queue<Integer> que = new LinkedList<>();
		que.add(0);
		if (isVisited[0])
			return result;
		isVisited[0] = true;
		while (!que.isEmpty()) {
			int top = que.poll();
			result++;

			List<Integer> abjList = adj.getOrDefault(top, List.of());
			for (int ver : abjList) {
				if (!isVisited[ver]) {
					que.add(ver);
					isVisited[ver] = true;
				}
			}
		}
		return result;
	}
}

package pratice.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

// https://leetcode.com/problems/count-unreachable-pairs-of-nodes-in-an-undirected-graph/description/?envType=problem-list-v2&envId=graph
public class CountUnreachablePairOfNodes {
	public long countPairs(int n, int[][] edges) {
		Map<Integer, List<Integer>> map = new HashMap<>();
		for (int[] edge : edges) {
			map.computeIfAbsent(edge[0], k -> new ArrayList<Integer>()).add(edge[1]);
			map.computeIfAbsent(edge[1], k -> new ArrayList<Integer>()).add(edge[0]);
		}

		return findResult(map, n);
	}

	public long findResult(Map<Integer, List<Integer>> map, int n) {
		boolean[] isVisited = new boolean[n];

		long res = 0;
		for (int i = 0; i < n; i++) {
			if (!isVisited[i]) {
				long count = dfs(map, isVisited, i);
				res += (n - count) * count;
			}
		}

		return res / 2;
	}

	public int bfs(Map<Integer, List<Integer>> map, boolean[] isVisited, int n, int u) {
		Stack<Integer> st = new Stack<>();
		st.add(u);
		int cnt = 1;
		isVisited[u] = true;

		while (!st.isEmpty()) {
			int top = st.pop();

			for (int v : map.getOrDefault(top, List.of())) {
				if (!isVisited[v]) {
					st.add(v);
					cnt++;
					isVisited[v] = true;
				}
			}
		}

		return cnt;
	}

	public int dfs(Map<Integer, List<Integer>> map, boolean[] isVisited, int u) {
		isVisited[u] = true;
		int cnt = 1;
		for (int i : map.getOrDefault(u, List.of())) {
			if (!isVisited[i]) {
				cnt += dfs(map, isVisited, i);
			}
		}
		return cnt;
	}

	// c2:optimization using dsu
	public void union(int[] parent, long[] size, int u, int v) {
		int pu = findParent(parent, u);
		int pv = findParent(parent, v);

		if (pu != pv) {
			if (size[pu] < size[pv]) {
				int tmp = pu;
				pu = pv;
				pv = tmp;
			}

			parent[pv] = pu;
			size[pu] += size[pv];
		}
	}

	public int findParent(int[] parent, int u) {
		if (u != parent[u]) {
			parent[u] = findParent(parent, parent[u]);
		}

		return parent[u];
	}

	public void init(int[] parent, long[] size, int n) {
		for (int i = 0; i < n; i++) {
			parent[i] = i;
			size[i] = 1;
		}
	}
}

package pratice.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Bipartition {
	public boolean possibleBipartition(int n, int[][] dislikes) {
		Map<Integer, List<Integer>> map = new HashMap<>();

		for (int i = 0; i < dislikes.length; i++) {
			int a = dislikes[i][0];
			int b = dislikes[i][1];

			map.computeIfAbsent(a, v -> new ArrayList<>()).add(b);
			map.computeIfAbsent(b, v -> new ArrayList<>()).add(a);
		}

		int[] color = new int[n + 1];
		Arrays.fill(color, -1);

		for (int i = 1; i <= n; i++) {
			if (color[i] == -1 && !canColored(map, color, n, i))
				return false;
		}

		return true;
	}

	public boolean canColored(Map<Integer, List<Integer>> map, int[] color, int n, int u) {
		Queue<Integer> que = new LinkedList<>();

		que.add(u);
		color[u] = 0;
		while (!que.isEmpty()) {
			int top = que.poll();
			for (int val : map.getOrDefault(top, List.of())) {
				if (color[val] == -1) {
					color[val] = 1 - color[top];
					que.add(val);
				} else {
					if (color[val] == color[top])
						return false;
				}
			}
		}
		return true;
	}

	// Dfs
	public boolean dfs(Map<Integer, List<Integer>> map, int[] color, int n, int u) {
		for (int val : map.getOrDefault(u, List.of())) {
			if (color[val] == -1) {
				color[val] = 1 - color[u];
				if (!dfs(map, color, n, val))
					return false;
			} else {
				if (color[val] == color[u])
					return false;
			}
		}

		return true;
	}

	// DSU

	public boolean Dsu(int n, int[][] dislikes) {
		int[] parent = new int[n + 1];
		for (int i = 1; i <= n; i++)
			parent[i] = i;

		int[] enemy = new int[n + 1];

		for (int[] d : dislikes) {
			int a = d[0], b = d[1];
			int pa = find(a, parent), pb = find(b, parent);

			// Nếu a và b cùng nhóm ⇒ mâu thuẫn
			if (pa == pb)
				return false;

			if (enemy[a] == 0)
				enemy[a] = b;
			else
				union(enemy[a], b, parent);

			if (enemy[b] == 0)
				enemy[b] = a;
			else
				union(enemy[b], a, parent);
		}

		return true;
	}

	private int find(int u, int[] parent) {
		if (u != parent[u])
			parent[u] = find(parent[u], parent);
		return parent[u];
	}

	private void union(int u, int v, int[] parent) {
		int pu = find(u, parent);
		int pv = find(v, parent);
		if (pu != pv)
			parent[pu] = pv;
	}
}
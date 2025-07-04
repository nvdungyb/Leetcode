package pratice.union_find;

// https://leetcode.com/problems/redundant-connection/description/?envType=problem-list-v2&envId=union-find
public class RedundantConnection {
	public int[] findRedundantConnection(int[][] edges) {
		int n = edges.length;

		int[] parent = new int[n + 1];
		for (int i = 1; i <= n; i++) {
			parent[i] = i;
		}

		int[] result = new int[2];
		for (int i = 0; i < n; i++) {
			union(edges[i][0], edges[i][1], parent, result);
		}

		return result;
	}

	public int findParent(int a, int[] parent) {
		if (a != parent[a]) {
			parent[a] = findParent(parent[a], parent);
		}

		return parent[a];
	}

	public void union(int u, int v, int[] parent, int[] result) {
		int rootU = findParent(u, parent);
		int rootV = findParent(v, parent);

		if (rootU != rootV) {
			parent[rootV] = rootU;
		} else {
			result[0] = u;
			result[1] = v;
		}
	}
}

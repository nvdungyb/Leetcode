package pratice.union_find;

// https://leetcode.com/problems/number-of-provinces/?envType=problem-list-v2&envId=union-find
public class NumberOfProvinces {
	public int findCircleNum(int[][] isConnected) {
		int n = isConnected.length;
		int[] parent = new int[n];

		for (int i = 0; i < n; i++) {
			parent[i] = i;
		}

		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				if (isConnected[i][j] == 1)
					union(isConnected, i, j, parent);
			}
		}

		int result = 0;
		for (int i = 0; i < n; i++) {
			if (i == parent[i])
				result += 1;
		}
		return result;
	}

	public void union(int[][] isConnected, int i, int j, int[] parent) {
		int a = findParent(i, parent);
		int b = findParent(j, parent);

		if (a != b) {
			parent[b] = a;
		}
	}

	public int findParent(int u, int[] parent) {
		if (u != parent[u]) {
			parent[u] = findParent(parent[u], parent);
		}
		return parent[u];
	}
}

package pratice.union_find;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConnectedComponent {
	public int countCompleteComponents(int n, int[][] edges) {
		int[] parent = new int[n];
		int[] size = new int[n];

		for (int i = 0; i < n; i++) {
			parent[i] = i;
		}
		Arrays.fill(size, 1);

		Map<Integer, Integer> degree = new HashMap<>();
		for (int i = 0; i < edges.length; i++) {
			int u = edges[i][0];
			int v = edges[i][1];

			degree.put(u, degree.getOrDefault(u, 0) + 1);
			degree.put(v, degree.getOrDefault(v, 0) + 1);

			union(u, v, parent, size);
		}

		HashMap<Integer, List<Integer>> map = new HashMap<>();
		for (int i = 0; i < n; i++) {
			int pi = findParent(i, parent);
			map.computeIfAbsent(pi, v -> new ArrayList<Integer>()).add(i);
		}

		int result = 0;
		for (Integer key : map.keySet()) {
			List<Integer> vertices = map.get(key);
			if (isConnectedComponent(vertices, degree))
				result++;
		}

		return result;
	}

	public boolean isConnectedComponent(List<Integer> vertices, Map<Integer, Integer> degree) {
		int size = vertices.size();
		for (int vertice : vertices) {
			int edgeNum = degree.getOrDefault(vertice, 0);
			if (edgeNum != size - 1)
				return false;
		}

		return true;
	}

	public void union(int u, int v, int[] parent, int[] size) {
		int pu = findParent(u, parent);
		int pv = findParent(v, parent);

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

	public int findParent(int u, int[] parent) {
		if (u != parent[u])
			parent[u] = findParent(parent[u], parent);
		return parent[u];
	}
}

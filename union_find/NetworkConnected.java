package pratice.union_find;

public class NetworkConnected {
	public int makeConnected(int n, int[][] connections) {
		int[] parent = new int[n];
		for (int i = 0; i < n; i++)
			parent[i] = i;

		int redundantConnect = 0;
		for (int[] connect : connections) {
			int u = connect[0];
			int v = connect[1];

			if (!union(u, v, parent))
				redundantConnect++;
		}

		int groupOfComputer = 0;
		for (int i = 0; i < n; i++) {
			int pi = findParent(i, parent);
			if (pi == i)
				groupOfComputer++;
		}

		if (groupOfComputer - 1 > redundantConnect)
			return -1;
		return groupOfComputer - 1;
	}

	public boolean union(int u, int v, int[] parent) {
		int pu = findParent(u, parent);
		int pv = findParent(v, parent);

		if (pu == pv)
			return false;

		if (pu > pv) {
			int tamp = pu;
			pu = pv;
			pv = tamp;
		}
		parent[pv] = pu;
		return true;
	}

	public int findParent(int u, int[] parent) {
		if (u != parent[u])
			parent[u] = findParent(parent[u], parent);
		return parent[u];
	}
}

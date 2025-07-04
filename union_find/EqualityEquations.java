package pratice.union_find;

// https://leetcode.com/problems/satisfiability-of-equality-equations/description/?envType=problem-list-v2&envId=union-find
public class EqualityEquations {
	public boolean equationsPossible(String[] equations) {
		int size = 'z' - 'a' + 1;
		int[] parent = new int[size];

		for (int i = 0; i < size; i++) {
			parent[i] = i;
		}

		for (String val : equations) {
			int u = val.charAt(0) - 'a';
			int v = val.charAt(3) - 'a';

			String mark = val.substring(1, 3);
			if (mark.equals("==")) {
				union(u, v, parent);
			}
		}

		for (String val : equations) {
			int u = val.charAt(0) - 'a';
			int v = val.charAt(3) - 'a';

			String mark = val.substring(1, 3);
			if (mark.equals("!=")) {
				int pu = findParent(u, parent);
				int pv = findParent(v, parent);

				if (pu == pv)
					return false;
			}
		}
		return true;
	}

	public void union(int u, int v, int[] parent) {
		int a = findParent(u, parent);
		int b = findParent(v, parent);

		if (a != b) {
			parent[b] = a;
		}
	}

	public int findParent(int u, int[] parent) {
		if (u != parent[u])
			parent[u] = findParent(parent[u], parent);
		return parent[u];
	}
}

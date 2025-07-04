package pratice.union_find;

// https://leetcode.com/problems/lexicographically-smallest-equivalent-string/?envType=problem-list-v2&envId=union-find
public class SmallestEquivalentString {
	public String smallestEquivalentString(String s1, String s2, String baseStr) {
		int size = 'z' - 'a' + 1;
		int[] parent = new int[size];
		for (int i = 0; i < size; i++)
			parent[i] = i;

		for (int i = 0; i < s1.length(); i++) {
			int u = s1.charAt(i) - 'a';
			int v = s2.charAt(i) - 'a';

			union(u, v, parent);
		}

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < baseStr.length(); i++) {
			int u = baseStr.charAt(i) - 'a';
			int pu = findParent(u, parent);
			sb.append((char) (pu + 'a'));
		}
		return sb.toString();
	}

	public void union(int u, int v, int[] parent) {
		int pu = findParent(u, parent);
		int pv = findParent(v, parent);

		if (pu > pv) {
			int tmp = pu;
			pu = pv;
			pv = tmp;
		}
		parent[pv] = pu;
	}

	public int findParent(int u, int[] parent) {
		if (u != parent[u])
			parent[u] = findParent(parent[u], parent);
		return parent[u];
	}
}

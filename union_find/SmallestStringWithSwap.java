package pratice.union_find;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SmallestStringWithSwap {
	public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
		int size = s.length();
		int[] parent = new int[size];
		for (int i = 0; i < size; i++)
			parent[i] = i;

		for (List<Integer> list : pairs) {
			int u = list.get(0);
			int v = list.get(1);

			union(u, v, parent);
		}

		// We can use PriorityQueue here.
		Map<Integer, List<Character>> map = new HashMap<>();
		for (int i = 0; i < size; i++) {
			int pi = findParent(i, parent);
			map.computeIfAbsent(pi, v -> new ArrayList<Character>()).add(s.charAt(i));
		}

		// sort for the lexicographically smallest string
		for (List<Character> list : map.values()) {
			list.sort(Character::compareTo);
		}

		int[] idx = new int[size];
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < s.length(); i++) {
			int pi = findParent(i, parent);
			sb.append(map.get(pi).get(idx[pi]++));
		}

		return sb.toString();
	}

	public void union(int u, int v, int[] parent) {
		int pu = findParent(u, parent);
		int pv = findParent(v, parent);

		if (pu != pv) {
			if (pu > pv) {
				int tmp = pu;
				pu = pv;
				pv = tmp;
			}
			parent[pv] = pu;
		}
	}

	public int findParent(int u, int[] parent) {
		if (u != parent[u])
			parent[u] = findParent(parent[u], parent);
		return parent[u];
	}
}

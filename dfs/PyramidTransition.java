package dfs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

// https://leetcode.com/problems/pyramid-transition-matrix/description/?envType=problem-list-v2&envId=depth-first-search
public class PyramidTransition {
	public static boolean pyramidTransition(String bottom, List<String> allowed) {
		Map<String, Set<String>> map = new HashMap<>();
		for (String str : allowed) {
			map.computeIfAbsent(str.substring(0, 2), v -> new HashSet<String>()).add(str.substring(2));
		}

		return dfs(bottom, map);
	}

	public static boolean dfs(String bottom, Map<String, Set<String>> map) {
		if (bottom.length() == 1)
			return true;

		Queue<String> que = new LinkedList<>();
		for (int i = 0; i < bottom.length() - 1; i++) {
			String str = bottom.substring(i, i + 2);
			Set<String> st = map.getOrDefault(str, Set.of());
			if (st.size() == 0)
				return false;

			int queSize = que.size();
			if (queSize == 0) {
				for (String s : st)
					que.add(s);
			} else {
				for (int j = 0; j < queSize; j++) {
					String top = que.poll();
					for (String s : st) {
						que.add(top + s);
					}
				}
			}
		}

		int size = que.size();
		for (int i = 0; i < size; i++) {
			if (dfs(que.poll(), map))
				return true;
		}

		return false;
	}

	public static void main(String[] args) {
		String bottom = "BCD";
		List<String> allowed = List.of("BCC", "CDE", "CEA", "FFF");

		System.out.println(pyramidTransition(bottom, allowed));
	}
}

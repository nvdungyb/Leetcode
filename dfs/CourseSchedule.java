package pratice.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseSchedule {
	public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {
		Map<Integer, List<Integer>> map = new HashMap<>();

		init(prerequisites, map);

		boolean[][] reachable = new boolean[n][n];
		for (int i = 0; i < n; i++) {
			dfs(i, i, map, reachable);
		}

		List<Boolean> result = new ArrayList<>();
		for (int i = 0; i < queries.length; i++) {
			int first = queries[i][0];
			int second = queries[i][1];

			result.add(reachable[first][second]);
		}

		return result;
	}

	public void dfs(int start, int u, Map<Integer, List<Integer>> map, boolean[][] reachable) {
		List<Integer> child = map.getOrDefault(u, List.of());
		for (int val : child) {
			if (!reachable[start][val]) {
				reachable[start][val] = true;
				dfs(start, val, map, reachable);
			}
		}
	}

	public void init(int[][] prerequisites, Map<Integer, List<Integer>> map) {
		for (int i = 0; i < prerequisites.length; i++) {
			int first = prerequisites[i][0];
			int second = prerequisites[i][1];

			map.computeIfAbsent(first, k -> new ArrayList<Integer>()).add(second);
		}
	}
}

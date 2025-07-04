package pratice.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/all-paths-from-source-to-target/?envType=problem-list-v2&envId=depth-first-search
public class AllPathToTarget {
	public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
		List<List<Integer>> result = new ArrayList<>();

		int n = graph.length;
		Map<Integer, List<Integer>> map = new HashMap<>();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < graph[i].length; j++)
				map.computeIfAbsent(i, t -> new ArrayList<Integer>()).add(graph[i][j]);
		}

		dfs(map, 0, n - 1, result, new ArrayList<Integer>());
		return result;
	}

	public void dfs(Map<Integer, List<Integer>> map, int start, int end, List<List<Integer>> result,
			List<Integer> contain) {
		contain.add(start);

		if (start == end) {
			result.add(List.copyOf(contain));
		}

		for (int u : map.getOrDefault(start, List.of())) {
			dfs(map, u, end, result, contain);
		}

		contain.removeLast();
	}
}

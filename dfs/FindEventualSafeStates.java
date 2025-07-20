package pratice.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/find-eventual-safe-states/description/?envType=problem-list-v2&envId=depth-first-search
public class FindEventualSafeStates {
	public List<Integer> eventualSafeNodes(int[][] graph) {
		int n = graph.length;
		boolean[] isVisited = new boolean[n];

		List<Integer> result = new ArrayList<>();
		Map<Integer, Boolean> terminal = new HashMap<>();
		for (int i = 0; i < n; i++) {
			if (graph[i].length == 0) {
				terminal.put(i, true);
				result.add(i);
			}
		}

		for (int i = 0; i < n; i++) {
			if (!isVisited[i]) {
				dfs(graph, terminal, isVisited, result, i);
			}
		}

		result.sort(Integer::compareTo);

		return result;
	}

	public boolean dfs(int[][] graph, Map<Integer, Boolean> terminal, boolean[] isVisited, List<Integer> result,
			int verticle) {
		if (terminal.containsKey(verticle)) {
			return true;
		}

		if (isVisited[verticle])
			return false;

		isVisited[verticle] = true;
		boolean isSafeNode = true;
		for (int nextVerticel : graph[verticle]) {
			if (!dfs(graph, terminal, isVisited, result, nextVerticel))
				isSafeNode = false;
		}

		if (isSafeNode) {
			result.add(verticle);
			terminal.put(verticle, true);
		}

		return isSafeNode;
	}

	// optimized version
//    public List<Integer> eventualSafeNodes(int[][] graph) {
//        int n = graph.length;
//        int[] state = new int[n]; // 0: unknown, 1: visiting, 2: safe
//        List<Integer> result = new ArrayList<>();
//
//        for (int i = 0; i < n; i++) {
//            if (dfs(graph, state, i)) {
//                result.add(i);
//            }
//        }
//
//        return result;
//    }
//
//    private boolean dfs(int[][] graph, int[] state, int node) {
//        if (state[node] == 1) return false; // cycle detected
//        if (state[node] == 2) return true;  // already known as safe
//
//        state[node] = 1; // mark as visiting
//
//        for (int next : graph[node]) {
//            if (!dfs(graph, state, next)) {
//                return false;
//            }
//        }
//
//        state[node] = 2; // mark as safe
//        return true;
//    }
}

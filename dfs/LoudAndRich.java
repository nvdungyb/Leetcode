package pratice.dfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/loud-and-rich/description/?envType=problem-list-v2&envId=depth-first-search
public class LoudAndRich {
	public int[] loudAndRich(int[][] richer, int[] quiet) {
		int n = quiet.length;
		int[] answer = new int[n];
		Arrays.fill(answer, -1);

		Map<Integer, List<Integer>> map = new HashMap<>();
		for (int[] val : richer) {
			map.computeIfAbsent(val[1], v -> new ArrayList<Integer>()).add(val[0]);
		}

		for (int i = 0; i < n; i++) {
			if (answer[i] == -1) {
				dfs(map, quiet, answer, i);
			}
		}

		return answer;
	}

	public Pair dfs(Map<Integer, List<Integer>> map, int[] quiet, int[] answer, int u) {
		if (answer[u] != -1) {
			return new Pair(answer[u], quiet[answer[u]]);
		}

		Pair ans = new Pair(u, quiet[u]);
		for (int val : map.getOrDefault(u, List.of())) {
			Pair pa = dfs(map, quiet, answer, val);
			if (pa.quiet < ans.quiet)
				ans = pa;
		}

		answer[u] = ans.u;
		return ans;
	}

	class Pair {
		int u, quiet;

		public Pair(int u, int quiet) {
			this.u = u;
			this.quiet = quiet;
		}
	}
}

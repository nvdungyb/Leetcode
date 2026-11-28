package bfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

// https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/description/?envType=problem-list-v2&envId=breadth-first-search
public class Reorder_Routes {
	public int minReorder(int n, int[][] connections) {
		Map<Integer, List<Integer>> in = new HashMap<>();
		Map<Integer, List<Integer>> out = new HashMap<>();

		for (int[] con : connections) {
			out.computeIfAbsent(con[0], k -> new ArrayList<>()).add(con[1]);
			in.computeIfAbsent(con[1], k -> new ArrayList<>()).add(con[0]);
		}

		return bfs(in, out, n, 0);
	}

	private int bfs(Map<Integer, List<Integer>> in, Map<Integer, List<Integer>> out, int n, int u) {
		int res = 0;
		boolean[] isVisited = new boolean[n];
		Queue<Integer> que = new LinkedList<>();
		que.add(u);
		isVisited[u] = true;
		while (!que.isEmpty()) {
			int top = que.poll();
			for (int ov : out.getOrDefault(top, List.of())) {
				if (!isVisited[ov]) {
					que.add(ov);
					isVisited[ov] = true;
					res++;
				}
			}

			for (int iv : in.getOrDefault(top, List.of())) {
				if (!isVisited[iv]) {
					que.add(iv);
					isVisited[iv] = true;
				}
			}
		}
		return res;
	}
}

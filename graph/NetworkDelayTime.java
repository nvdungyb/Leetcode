package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

// https://leetcode.com/problems/network-delay-time/description/?envType=problem-list-v2&envId=depth-first-search
public class NetworkDelayTime {
	public int networkDelayTime(int[][] times, int n, int k) {
		// init distance from n
		int[] dist = new int[n + 1];
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[k] = 0;

		Map<Integer, List<Pair>> map = new HashMap<>();
		for (int[] time : times) {
			map.computeIfAbsent(time[0], v -> new ArrayList<Pair>()).add(new Pair(time[1], time[2]));
		}

		PriorityQueue<Pair> que = new PriorityQueue<>();
		que.add(new Pair(k, 0));

		while (!que.isEmpty()) {
			Pair top = que.poll();
			int u = top.x;
			int kc = top.y;

			if (kc > dist[u])
				continue;

			for (Pair pair : map.getOrDefault(u, List.of())) {
				int v = pair.x;
				int w = pair.y;

				if (dist[v] > dist[u] + w) {
					dist[v] = dist[u] + w;
					que.add(new Pair(v, dist[v]));
				}

			}
		}

		int result = -1;
		for (int i = 1; i <= n; i++) {
			result = Math.max(result, dist[i]);
		}

		return result == Integer.MAX_VALUE ? -1 : result;
	}

	class Pair implements Comparable<Pair> {
		int x, y;

		Pair(int x, int y) {
			this.x = x;
			this.y = y;
		}

		public int compareTo(Pair o) {
			return Integer.compare(this.y, o.y);
		}
	}
}

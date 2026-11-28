package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

// https://leetcode.com/problems/cheapest-flights-within-k-stops/description/?envType=problem-list-v2&envId=depth-first-search
public class CheapestFlightWithinKStops {

	// Using dijikstra with condition
	public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
		int[][] dist = new int[k + 2][n];
		for (int[] dis : dist)
			Arrays.fill(dis, Integer.MAX_VALUE);

		dist[0][src] = 0;

		Map<Integer, List<Pair>> map = new HashMap<>();
		for (int[] flight : flights) {
			map.computeIfAbsent(flight[0], v -> new ArrayList<Pair>()).add(new Pair(flight[1], flight[2], 0));
		}

		PriorityQueue<Pair> que = new PriorityQueue<>();
		que.add(new Pair(src, 0, 0));
		while (!que.isEmpty()) {
			Pair top = que.poll();
			int u = top.u;
			int kc = top.w;
			int stop = top.stop;

			if (u == dst)
				return kc;

			if (kc > dist[stop][u])
				continue;

			for (Pair pair : map.getOrDefault(u, List.of())) {
				int v = pair.u;
				int w = pair.w;
				if (stop <= k && dist[stop + 1][v] > dist[stop][u] + w) {
					dist[stop + 1][v] = dist[stop][u] + w;
					que.add(new Pair(v, dist[stop + 1][v], stop + 1));
				}
			}
		}

//		int result = Integer.MAX_VALUE;
//		for (int i = 0; i <= k + 1; i++) {
//			result = Math.min(result, dist[i][dst]);
//		}
//
//		return result == Integer.MAX_VALUE ? -1 : result;
		return -1;
	}

	class Pair implements Comparable<Pair> {
		int u, w, stop;

		Pair(int u, int w, int stop) {
			this.u = u;
			this.w = w;
			this.stop = stop;
		}

		public int compareTo(Pair o) {
			return Integer.compare(this.w, o.w);
		}
	}

	// Using BellmanFord
	public int findCheapestPrice_BellmanFord(int n, int[][] flights, int src, int dst, int k) {
		int[] dist = new int[n];
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[src] = 0;

		for (int i = 0; i <= k; i++) {
			int[] distClone = dist.clone();
			for (int[] flight : flights) {
				int u = flight[0];
				int v = flight[1];
				int w = flight[2];
				if (dist[u] != Integer.MAX_VALUE && distClone[v] > dist[u] + w)
					distClone[v] = dist[u] + w;
			}

			dist = distClone;
		}

		return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
	}
}

package dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/description/?envType=problem-list-v2&envId=depth-first-search
public class MostStonesRemovedWithSameRowOrColumn {
	public int removeStones(int[][] stones) {
		Map<Integer, List<int[]>> mapX = new HashMap<>();
		Map<Integer, List<int[]>> mapY = new HashMap<>();

		for (int[] s : stones) {
			mapX.computeIfAbsent(s[0], k -> new ArrayList<>()).add(s);
			mapY.computeIfAbsent(s[1], k -> new ArrayList<>()).add(s);
		}

		Set<Long> visited = new HashSet<>();
		int components = 0;

		for (int[] s : stones) {
			long key = encode(s);
			if (!visited.contains(key)) {
				components++;
				dfs(s, mapX, mapY, visited);
			}
		}

		return stones.length - components;
	}

	private void dfs(int[] s, Map<Integer, List<int[]>> mapX, Map<Integer, List<int[]>> mapY, Set<Long> visited) {

		long key = encode(s);
		visited.add(key);

		for (int[] nxt : mapX.getOrDefault(s[0], List.of()))
			if (!visited.contains(encode(nxt)))
				dfs(nxt, mapX, mapY, visited);

		for (int[] nxt : mapY.getOrDefault(s[1], List.of()))
			if (!visited.contains(encode(nxt)))
				dfs(nxt, mapX, mapY, visited);
	}

	private long encode(int[] s) {
		return ((long) s[0] << 32) | s[1];
	}

}

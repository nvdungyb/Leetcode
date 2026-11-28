package graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

// https://leetcode.com/problems/minimum-height-trees/?envType=problem-list-v2&envId=depth-first-search
public class MinimumHeightTrees {

	public List<Integer> findMinHeightTrees(int n, int[][] edges) {
		if (n <= 0)
			return Collections.emptyList();
		if (n == 1)
			return Collections.singletonList(0);

		// xây dựng adjacency list bằng Set để xóa nhanh
		List<Set<Integer>> adj = new ArrayList<>(n);
		int[] degree = new int[n];
		for (int i = 0; i < n; i++) {
			adj.add(new HashSet<>());
		}
		for (int[] e : edges) {
			int u = e[0], v = e[1];
			adj.get(u).add(v);
			adj.get(v).add(u);
			degree[u]++;
			degree[v]++;
		}

		// khởi tạo lá: đỉnh có độ là 1
		Queue<Integer> leaves = new ArrayDeque<>();
		for (int i = 0; i < n; i++) {
			if (degree[i] == 1) {
				leaves.add(i);
			}
		}

		int remaining = n;
		// loại bỏ lá theo lớp đến khi còn <=2 đỉnh
		while (remaining > 2) {
			int sz = leaves.size();
			remaining -= sz;
			Queue<Integer> newLeaves = new ArrayDeque<>();
			for (int i = 0; i < sz; i++) {
				int leaf = leaves.poll();
				// loại bỏ lá khỏi đồ thị
				for (int neighbor : adj.get(leaf)) {
					adj.get(neighbor).remove(leaf);
					degree[neighbor]--;
					if (degree[neighbor] == 1) {
						newLeaves.add(neighbor);
					}
				}
				// clear để tránh revisit (không bắt buộc)
				adj.get(leaf).clear();
				degree[leaf] = 0;
			}
			leaves = newLeaves;
		}

		// những lá còn lại là trung tâm (1 hoặc 2 đỉnh)
		return new ArrayList<>(leaves);
	}
}

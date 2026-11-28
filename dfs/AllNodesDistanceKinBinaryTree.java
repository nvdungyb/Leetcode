package dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/description/?envType=problem-list-v2&envId=depth-first-search
public class AllNodesDistanceKinBinaryTree {
	public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
		Map<Integer, List<Integer>> map = new HashMap<>();
		dfs(root, map);

		List<Integer> result = new ArrayList<>();
		boolean[] isVisited = new boolean[505];
		findResult(map, result, isVisited, target.val, k);

		return result;
	}

	public void findResult(Map<Integer, List<Integer>> map, List<Integer> result, boolean[] isVisited, int u, int k) {
		if (k == 0) {
			result.add(u);
			return;
		}

		isVisited[u] = true;
		for (int v : map.getOrDefault(u, List.of())) {
			if (!isVisited[v])
				findResult(map, result, isVisited, v, k - 1);
		}
	}

	public void dfs(TreeNode root, Map<Integer, List<Integer>> map) {
		if (root == null)
			return;

		if (root.left != null) {
			map.computeIfAbsent(root.val, v -> new ArrayList<Integer>()).add(root.left.val);
			map.computeIfAbsent(root.left.val, v -> new ArrayList<Integer>()).add(root.val);
		}
		if (root.right != null) {
			map.computeIfAbsent(root.val, v -> new ArrayList<Integer>()).add(root.right.val);
			map.computeIfAbsent(root.right.val, v -> new ArrayList<Integer>()).add(root.val);
		}

		dfs(root.left, map);
		dfs(root.right, map);
	}
}

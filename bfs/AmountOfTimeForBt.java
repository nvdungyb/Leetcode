package bfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import dfs.TreeNode;

// https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/description/
public class AmountOfTimeForBt {
	public int amountOfTime(TreeNode root, int start) {
		Map<Integer, List<Integer>> adj = new HashMap<>();
		bfs(root, adj);

		Set<Integer> isVisited = new HashSet<>();

		return findResult(adj, start, isVisited);
	}

	public void bfs(TreeNode root, Map<Integer, List<Integer>> map) {
		Queue<TreeNode> que = new LinkedList<>();
		que.add(root);
		while (!que.isEmpty()) {
			TreeNode top = que.poll();
			if (top.left != null) {
				que.add(top.left);
				map.computeIfAbsent(top.val, ls -> new ArrayList<>()).add(top.left.val);
				map.computeIfAbsent(top.left.val, ls -> new ArrayList<>()).add(top.val);
			}

			if (top.right != null) {
				que.add(top.right);
				map.computeIfAbsent(top.val, ls -> new ArrayList<>()).add(top.right.val);
				map.computeIfAbsent(top.right.val, ls -> new ArrayList<>()).add(top.val);
			}
		}
	}

	public int findResult(Map<Integer, List<Integer>> adj, int start, Set<Integer> isVisited) {
		int res = 0;
		Queue<Integer> que = new LinkedList<>();
		que.add(start);
		isVisited.add(start);
		while (!que.isEmpty()) {
			int queSize = que.size();
			res++;
			for (int i = 0; i < queSize; i++) {
				int top = que.poll();
				List<Integer> list = adj.getOrDefault(top, List.of());
				for (int val : list) {
					if (!isVisited.contains(val)) {
						que.add(val);
						isVisited.add(val);
					}
				}
			}
		}
		return res - 1;
	}
}

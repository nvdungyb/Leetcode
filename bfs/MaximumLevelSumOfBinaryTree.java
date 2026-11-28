package bfs;

import java.util.LinkedList;
import java.util.Queue;

import dfs.TreeNode;

// https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/description/?envType=problem-list-v2&envId=breadth-first-search
public class MaximumLevelSumOfBinaryTree {
	public int maxLevelSum(TreeNode root) {
		int level = 1;
		int maximumLevel = level;
		int maximal = root.val;
		Queue<TreeNode> que = new LinkedList<>();
		que.add(root);
		while (!que.isEmpty()) {
			int size = que.size();
			int levelSum = 0;
			for (int i = 0; i < size; i++) {
				TreeNode top = que.poll();
				levelSum += top.val;
				
				if (top.left != null)
					que.add(top.left);
				if (top.right != null)
					que.add(top.right);
			}

			if (levelSum > maximal) {
				maximumLevel = level;
				maximal = levelSum;
			}

			level++;
		}

		return maximumLevel;
	}
}

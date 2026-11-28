package bfs;

import java.util.LinkedList;
import java.util.Queue;

import dfs.TreeNode;

// https://leetcode.com/problems/complete-binary-tree-inserter/?envType=problem-list-v2&envId=breadth-first-search
public class CompleteBinaryTree {
	private TreeNode root;
	private Queue<TreeNode> que = new LinkedList<>();

	public CompleteBinaryTree(TreeNode root) {
		this.root = root;
		this.que.add(root);
	}

	public int insert(int val) {
		TreeNode node = new TreeNode(val);

		TreeNode res = null;
		while (!que.isEmpty()) {
			TreeNode first = que.peek();
			if (first.left == null) {
				first.left = node;
				res = first;
				break;
			} else if (first.right == null) {
				first.right = node;
				res = first;
				break;
			} else {
				que.poll();
				que.add(first.left);
				que.add(first.right);
			}
		}

		return res.val;
	}

	public TreeNode get_root() {
		return this.root;
	}
}

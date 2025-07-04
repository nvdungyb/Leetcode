package pratice.bfs;

import java.util.LinkedList;
import java.util.Queue;

import pratice.dfs.TreeNode;

// https://leetcode.com/problems/find-bottom-left-tree-value/description/?envType=problem-list-v2&envId=depth-first-search
public class BottomLeftValue {
	public int bfs(TreeNode root) {
		Queue<TreeNode> que = new LinkedList<>();
		que.add(root);

		TreeNode result = null;
		while (!que.isEmpty()) {
			int n = que.size();
			for (int i = 0; i < n; i++) {
				TreeNode top = que.poll();

				if (top.right != null)
					que.add(top.right);

				if (top.left != null)
					que.add(top.left);

				result = top;
			}
		}

		return result == null ? -1 : result.val;
	}
}

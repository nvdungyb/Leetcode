package pratice.dfs;

// https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/description/
public class LowestCommonAncestorOfDeepestLeaves {

	// todo: Can we optimized this solution.
	public TreeNode lcaDeepestLeaves(TreeNode root) {
		if (root == null)
			return root;

		int maxHeight = dfs(root);

		return findResult(root, maxHeight, 1);
	}

	public TreeNode findResult(TreeNode root, int maxHeight, int currHeight) {
		if (root == null)
			return root;

		int leftHeight = dfs(root.left);
		int rightHeight = dfs(root.right);

		TreeNode res = root;
		if (leftHeight + currHeight == maxHeight && rightHeight + currHeight == maxHeight)
			return res;
		else if (leftHeight > rightHeight) {
			res = findResult(root.left, maxHeight, currHeight + 1);
		} else {
			res = findResult(root.right, maxHeight, currHeight + 1);
		}

		return res;
	}

	public int dfs(TreeNode root) {
		if (root == null)
			return 0;

		return Math.max(dfs(root.left), dfs(root.right)) + 1;
	}

	// ChatGpt optimized.
//	class Solution {
//		public TreeNode lcaDeepestLeaves(TreeNode root) {
//			return helper(root).node;
//		}
//
//		private Pair helper(TreeNode root) {
//			if (root == null)
//				return new Pair(null, 0);
//
//			Pair left = helper(root.left);
//			Pair right = helper(root.right);
//
//			if (left.depth == right.depth) {
//				return new Pair(root, left.depth + 1);
//			} else if (left.depth > right.depth) {
//				return new Pair(left.node, left.depth + 1);
//			} else {
//				return new Pair(right.node, right.depth + 1);
//			}
//		}
//
//		private static class Pair {
//			TreeNode node;
//			int depth;
//
//			Pair(TreeNode n, int d) {
//				node = n;
//				depth = d;
//			}
//		}
//	}
}

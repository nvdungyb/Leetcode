package dfs;

// https://leetcode.com/problems/insufficient-nodes-in-root-to-leaf-paths/description/
public class InsufficientNodesInRootToLeafPaths {
	public TreeNode sufficientSubset(TreeNode root, int limit) {
		if (!dfs(root, limit, 0))
			return null;

		return root;
	}

	public boolean dfs(TreeNode root, int limit, int sum) {
		if (root.left == null && root.right == null) {
			return sum + root.val < limit ? false : true;
		}

		boolean left = false;
		if (root.left != null)
			left = dfs(root.left, limit, sum + root.val);

		boolean right = false;
		if (root.right != null)
			right = dfs(root.right, limit, sum + root.val);

		if (!left && !right)
			return false;

		if (!left)
			root.left = null;
		if (!right)
			root.right = null;

		return true;
	}
}

package pratice.dfs;

public class BinaryTreePruning {
	public TreeNode pruneTree(TreeNode root) {
		if (dfs(root))
			return null;

		return root;
	}

	public boolean dfs(TreeNode root) {
		if (root == null)
			return true;

		boolean left = dfs(root.left);
		boolean right = dfs(root.right);

		if (left)
			root.left = null;
		if (right)
			root.right = null;

		return root.val == 0 && left && right;
	}
}

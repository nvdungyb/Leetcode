package pratice.dfs;

public class BooleanBinaryTree {
	public boolean evaluateTree(TreeNode root) {
		return dfs(root);
	}

	public boolean dfs(TreeNode root) {
		if (root.left == null && root.right == null)
			return root.val == 1;

		boolean left = dfs(root.left);
		boolean right = dfs(root.right);
		return root.val == 2 ? left || right : left && right;
	}
}

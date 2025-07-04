package pratice.dfs;

public class SumRootToLeaf {
	public int sumRootToLeaf(TreeNode root) {
		return dfs(root, 0);
	}

	private int dfs(TreeNode node, int current) {
		if (node == null)
			return 0;

		int value = current * 2 + node.val;

		if (node.left == null && node.right == null)
			return value;

		return dfs(node.left, value) + dfs(node.right, value);
	}

}

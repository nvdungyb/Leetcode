package pratice.dfs;

// https://leetcode.com/problems/diameter-of-binary-tree/description/
public class DiameterOfBinaryTree {

	private int result = 0;

	public int diametterOfBinaryTree(TreeNode root) {
		dfs(root);
		return result;
	}

	private int dfs(TreeNode node) {
		if (node == null)
			return 0;

		int left = dfs(node.left);
		int right = dfs(node.right);

		result = Math.max(result, left + right);
		return Math.max(left, right) + 1;
	}
}

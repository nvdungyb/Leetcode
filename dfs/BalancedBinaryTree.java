package pratice.dfs;

public class BalancedBinaryTree {
	public static boolean isBalanced(TreeNode root) {
		return checkDepth(root) != -1;
	}

	public static int checkDepth(TreeNode node) {
		if (node == null)
			return 0;

		int leftDepth = checkDepth(node.left);
		if (leftDepth == -1)
			return -1;

		int rightDepth = checkDepth(node.right);
		if (rightDepth == -1)
			return -1;

		if (Math.abs(leftDepth - rightDepth) > 1)
			return -1;

		return Math.max(leftDepth, rightDepth) + 1;
	}
}

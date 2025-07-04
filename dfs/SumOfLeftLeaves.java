package pratice.dfs;

public class SumOfLeftLeaves {
	public static int sumOfLeftLeaves(TreeNode root) {
		if (root == null)
			return 0;

		int sum = 0;
		if (root.left != null && isLeaf(root.left)) {
			sum += root.left.val;
		} else {
			sum += sumOfLeftLeaves(root.left);
		}

		return sum += sumOfLeftLeaves(root.right);
	}

	public static boolean isLeaf(TreeNode node) {
		return node.left == null && node.right == null;
	}
}

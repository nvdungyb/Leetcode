package pratice.dfs;

public class BinaryTreeTilt {
	private static int result = 0;

	public static int findTilt(TreeNode root) {
		dfs(root);
		return result;
	}

	public static int dfs(TreeNode root) {
		if (root == null)
			return 0;

		int leftTilt = dfs(root.left);
		int rightTilt = dfs(root.right);

		result += Math.abs(leftTilt - rightTilt);
		return leftTilt + rightTilt + root.val;
	}
}

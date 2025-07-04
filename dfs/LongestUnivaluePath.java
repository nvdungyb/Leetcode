package pratice.dfs;

// https://leetcode.com/problems/longest-univalue-path/description/
public class LongestUnivaluePath {
	private static int maxLen = 0;

	public static int longestUnivaluePath(TreeNode root) {
		dfs(root);
		return maxLen;
	}

	public static int dfs(TreeNode node) {
		if (node == null)
			return 0;

		int leftChildPath = dfs(node.left);
		int rightChildPath = dfs(node.right);

		int left = 0, right = 0;
		if (node.left != null && node.left.val == node.val)
			left = leftChildPath + 1;
		if (node.right != null && node.right.val == node.val)
			right = rightChildPath + 1;

		maxLen = Math.max(maxLen, left + right);

		return Math.max(left, right);
	}
}

package dfs;

// https://leetcode.com/problems/house-robber-iii/description/?envType=problem-list-v2&envId=depth-first-search
public class HouseRobber_III {
	public int rob(TreeNode root) {
		int[] result = dfs(root);
		return Math.max(result[0], result[1]);
	}

	public int[] dfs(TreeNode root) {
		if (root == null)
			return new int[] { 0, 0 };

		int[] left = dfs(root.left);
		int[] right = dfs(root.right);

		int chooseRoot = root.val + left[1] + right[1];

		int notChooseRoot = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);

		return new int[] { chooseRoot, notChooseRoot };
	}
}

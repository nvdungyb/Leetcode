package arrays;

import dfs.TreeNode;

public class SortedArraysToBst {
	public TreeNode sortedArrayToBST(int[] nums) {
		return dfs(nums, 0, nums.length - 1);
	}

	public TreeNode dfs(int[] nums, int l, int r) {
		if (l > r)
			return null;

		int mid = (l + r) / 2;
		TreeNode left = dfs(nums, l, mid - 1);
		TreeNode right = dfs(nums, mid + 1, r);
		TreeNode root = new TreeNode(nums[mid]);
		root.left = left;
		root.right = right;

		return root;
	}
}

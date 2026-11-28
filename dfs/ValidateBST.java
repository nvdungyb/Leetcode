package dfs;

// https://leetcode.com/problems/validate-binary-search-tree/submissions/2050321611/?envType=problem-list-v2&envId=depth-first-search
public class ValidateBST {

	public boolean isValidBST(TreeNode root) {
		return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
	}

	private boolean isValid(TreeNode root, long min_val, long max_val) {
		if (root == null)
			return true;

		if (root.val <= min_val || root.val >= max_val)
			return false;

		return isValid(root.left, min_val, root.val) && isValid(root.right, root.val, max_val);
	}

}

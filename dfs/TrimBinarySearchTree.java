package pratice.dfs;

// https://leetcode.com/problems/trim-a-binary-search-tree/description/?envType=problem-list-v2&envId=depth-first-search
public class TrimBinarySearchTree {
	public static TreeNode trimBST(TreeNode root, int low, int high) {
		if (root == null)
			return root;

		if (root.val < low)
			return trimBST(root.right, low, high);
		if (root.val > high)
			return trimBST(root.left, low, high);

		root.left = trimBST(root.left, low, high);
		root.right = trimBST(root.right, low, high);
		return root;
	}
}

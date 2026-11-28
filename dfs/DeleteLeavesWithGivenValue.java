package dfs;

// https://leetcode.com/problems/delete-leaves-with-a-given-value/description/?envType=problem-list-v2&envId=depth-first-search
public class DeleteLeavesWithGivenValue {
	public TreeNode removeLeafNodes(TreeNode root, int target) {
		if (root == null)
			return root;

		root.left = removeLeafNodes(root.left, target);
		root.right = removeLeafNodes(root.right, target);

		if (root.val == target && root.left == null && root.right == null)
			return null;

		return root;
	}
}

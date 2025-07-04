package pratice.dfs;

// https://leetcode.com/problems/invert-binary-tree/description/?envType=problem-list-v2&envId=depth-first-search
public class InvertBinaryTree {
	public TreeNode invertTree(TreeNode root) {
		return dfs(root);
	}

	public TreeNode dfs(TreeNode root) {
		if (root == null)
			return null;

		TreeNode tmp = dfs(root.left);
		root.left = dfs(root.right);
		root.right = tmp;

		return root;
	}
}

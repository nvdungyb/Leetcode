package pratice.dfs;

// https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/?envType=problem-list-v2&envId=depth-first-search
public class LowestCommonAncestor {
	public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
		return dfs(root, p, q);
	}

	public TreeNode dfs(TreeNode root, TreeNode p, TreeNode q) {
		if (root == null)
			return null;

		if (root == p || root == q)
			return root;

		TreeNode left = dfs(root.left, p, q);
		TreeNode right = dfs(root.right, p, q);

		if (left == null || right == null)
			return left == null ? right : left;
		else
			return root;
	}
}

package pratice.dfs;

// https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/?envType=problem-list-v2&envId=depth-first-search
public class CommonAccesstorInBst {
	public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
		if (p.val > q.val) {
			TreeNode tmp = p;
			p = q;
			q = tmp;
		}

		return dfs(root, p, q);
	}

	public TreeNode dfs(TreeNode root, TreeNode p, TreeNode q) {
		if (root == null)
			return null;

		if (root.val > q.val)
			return dfs(root.left, p, q);
		else if (root.val < p.val)
			return dfs(root.right, p, q);
		else
			return root;
	}

	public TreeNode findResult(TreeNode root, TreeNode p, TreeNode q) {
		TreeNode result = null;

		while (root != null) {
			if (root.val > q.val)
				root = root.left;
			else if (root.val < p.val)
				root = root.right;
			else {
				result = root;
				break;
			}
		}

		return result;
	}
}

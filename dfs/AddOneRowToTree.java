package pratice.dfs;

// https://leetcode.com/problems/add-one-row-to-tree/description/?envType=problem-list-v2&envId=depth-first-search
public class AddOneRowToTree {
	public TreeNode addOneRow(TreeNode root, int val, int depth) {
		if (depth == 1) {
			TreeNode newRoot = new TreeNode(val);
			newRoot.left = root;
			return newRoot;
		}

		dfs(root, val, depth, 1);

		return root;
	}

	public void dfs(TreeNode root, int val, int targetDepth, int depth) {
		if (root == null)
			return;

		if (depth == targetDepth - 1) {
			TreeNode leftNode = root.left;
			root.left = new TreeNode(val);
			root.left.left = leftNode;

			TreeNode rightNode = root.right;
			root.right = new TreeNode(val);
			root.right.right = rightNode;
			
		} else if (depth < targetDepth - 1) {
			dfs(root.left, val, targetDepth, depth + 1);
			dfs(root.right, val, targetDepth, depth + 1);
		}
	}
}

package pratice.dfs;

// https://leetcode.com/problems/merge-two-binary-trees/description/?envType=problem-list-v2&envId=depth-first-search
public class MergeTwoBinaryTree {
	public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
		if (root1 == null && root2 == null)
			return null;

		TreeNode node1 = root1;
		TreeNode node2 = root2;

		if (root1 == null)
			node1 = new TreeNode(0);

		if (node2 == null)
			node2 = new TreeNode(0);

		TreeNode root = new TreeNode(node1.val + node2.val);
		root.left = mergeTrees(node1.left, node2.left);
		root.right = mergeTrees(node1.right, node2.right);

		return root;
	}
}

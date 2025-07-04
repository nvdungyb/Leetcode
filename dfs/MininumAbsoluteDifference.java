package pratice.dfs;

// https://leetcode.com/problems/minimum-absolute-difference-in-bst/?envType=problem-list-v2&envId=depth-first-search
public class MininumAbsoluteDifference {

	// khoảng cách nhỏ nhất giữa 2 node bất kì trong bst <=> khoảng cách nhỏ nhất
	// giữa 2 phần tử khi duyệt theo in-order
	private TreeNode prev = null;

	public int getMinimumDifference(TreeNode root) {
		return minimumDifference(root);
	}

	private int minimumDifference(TreeNode node) {
		if (node == null)
			return Integer.MAX_VALUE;

		int ans = minimumDifference(node.left);

		if (prev != null)
			ans = Math.min(ans, node.val - prev.val);

		prev = node;
		ans = Math.min(ans, minimumDifference(node.right));

		return ans;
	}

	// My first solution
	public int getMinimumDifference(TreeNode root, Boolean fail) {
		if (root == null)
			return Integer.MAX_VALUE;

		int res = Integer.MAX_VALUE;

		if (root.left != null)
			res = Math.min(res, root.val - findMax(root.left));

		if (root.right != null)
			res = Math.min(res, findMin(root.right) - root.val);

		return Math.min(res, Math.min(getMinimumDifference(root.left), getMinimumDifference(root.right)));
	}

	public int findMax(TreeNode node) {
		if (node.right != null)
			return findMax(node.right);

		return node.val;
	}

	public int findMin(TreeNode node) {
		if (node.left != null)
			return findMin(node.left);

		return node.val;
	}
}

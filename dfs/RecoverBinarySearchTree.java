package dfs;

// https://leetcode.com/problems/recover-binary-search-tree/?envType=problem-list-v2&envId=depth-first-search
public class RecoverBinarySearchTree {
	private int idx = 0;

	public void recoverTree(TreeNode root) {
		int[] arr = new int[1001];
		idx = 0;
		dfs(root, arr);

		int n = idx;
		int secondIdx = -1;
		for (int i = 1; i < n; i++) {
			if (arr[i] < arr[i - 1])
				secondIdx = i;
		}

		int firstIdx = -1;
		int i = secondIdx - 1;
		while (i >= 0) {
			if (arr[i] > arr[secondIdx])
				firstIdx = i;
			i--;
		}

		idx = 0;
		recover(root, firstIdx, secondIdx, arr[firstIdx] + arr[secondIdx]);
	}

	public void recover(TreeNode root, int firstIdx, int secondIdx, int total) {
		if (root == null)
			return;

		recover(root.left, firstIdx, secondIdx, total);
		if (idx == firstIdx || idx == secondIdx)
			root.val = total - root.val;
		idx++;
		recover(root.right, firstIdx, secondIdx, total);
	}

	public void dfs(TreeNode root, int[] arr) {
		if (root == null)
			return;

		dfs(root.left, arr);
		arr[idx++] = root.val;
		dfs(root.right, arr);
	}

	// Optimized solution

	private static TreeNode firstNode;
	private static TreeNode secondNode;
	private static TreeNode prevNode = new TreeNode(Integer.MIN_VALUE);

	public static void recoverTreeOptimized(TreeNode root) {
		inorder(root);

		int tmp = firstNode.val;
		firstNode.val = secondNode.val;
		secondNode.val = tmp;
	}

	public static void inorder(TreeNode root) {
		if (root == null)
			return;

		inorder(root.left);

		if (prevNode.val > root.val && firstNode == null)
			firstNode = prevNode;

		if (prevNode.val > root.val && firstNode != null)
			secondNode = root;

		prevNode = root;

		inorder(root.right);
	}
}

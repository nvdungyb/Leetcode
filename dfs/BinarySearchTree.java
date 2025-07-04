package pratice.dfs;

import java.util.Arrays;
import java.util.stream.Collectors;

public class BinarySearchTree {
	public static TreeNode buildBalanceTree(int[] arr) {
		Arrays.sort(arr);

		TreeNode root = buildTree(arr, 0, arr.length - 1);

		return root;
	}

	private static TreeNode buildTree(int[] arr, int l, int r) {
		if (l > r)
			return null;

		int mid = (l + r) / 2;

		TreeNode node = new TreeNode(arr[mid]);
		node.left = buildTree(arr, l, mid - 1);
		node.right = buildTree(arr, mid + 1, r);

		return node;
	}

	public static TreeNode buildTree(int[] arr) {
		TreeNode root = new TreeNode(arr[0]);
		for (int i = 1; i < arr.length; i++) {
			root = buildBinarySearchTree(root, arr[i]);
		}

		return root;
	}

	private static TreeNode buildBinarySearchTree(TreeNode node, int val) {
		if (node == null)
			return new TreeNode(val);

		if (val > node.val)
			node.right = buildBinarySearchTree(node.right, val);
		else
			node.left = buildBinarySearchTree(node.left, val);
		return node;
	}

	public static void main(String[] args) {
		int[] arr = new int[] { 5, 3, 6, 2, 4, 1 };

		TreeNode root = buildBalanceTree(arr);
		String result = PreOrderTraversal.pretorderTraversal(root).stream().map(String::valueOf)
				.collect(Collectors.joining(", "));
		System.out.println(result);

		String result2 = PreOrderTraversal.pretorderTraversal(root).stream().map(String::valueOf)
				.collect(Collectors.joining(", "));
		System.out.println(result2);
	}
}

package pratice.dfs;

public class BinaryTree {
	public static TreeNode buildTree(Integer[] arr) {
		if (arr == null || arr.length == 0)
			return new TreeNode();

		TreeNode root = createTree(new TreeNode(arr[0]), arr, 0);

		return root;
	}

	private static TreeNode createTree(TreeNode root, Integer[] arr, int i) {
		if (i >= arr.length || arr[i] == null)
			return null;

		TreeNode node = new TreeNode(arr[i]);
		node.left = createTree(node, arr, 2 * i + 1);
		node.right = createTree(node, arr, 2 * i + 2);

		return node;
	}

	public static void main(String[] args) {
		Integer[] arr = new Integer[] { 1, 2, 3, 4, 5, null, 8, null, null, 6, 7, null, null, 9};

		TreeNode root = buildTree(arr);

		PostOrderTraversal.postorderTraversal(root).forEach(val -> System.out.print(val + " "));
	}
}

package pratice.dfs;

public class SubtreeOfAnotherTree {
	
	// cách này chưa ổn lắm, sử dụng duyệt toàn bộ đi.
	public static boolean isSubtree(TreeNode root, TreeNode subRoot) {
		String firstTree = postOrder(root);
		String secondTree = postOrder(subRoot);

		return firstTree.contains(secondTree);
	}

	public static String postOrder(TreeNode node) {
		if (node == null)
			return "#";

		String ans = "";
		ans += "$";
		ans += String.valueOf(node.val);
		ans += "$";
		ans += postOrder(node.left);
		ans += postOrder(node.right);
		return ans;
	}
}

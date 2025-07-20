package pratice.dfs;

public class ReverseOddLevels {
	public TreeNode reverseOddLevels(TreeNode root) {
		dfs(root.left, root.right, 1);

		return root;
	}

	public void dfs(TreeNode rootLeft, TreeNode rootRight, int level) {
		if (rootLeft == null || rootRight == null)
			return;

		if (level % 2 == 1) {
			int tmp = rootLeft.val;
			rootLeft.val = rootRight.val;
			rootRight.val = tmp;
		}

		dfs(rootLeft.left, rootRight.right, level + 1);
		dfs(rootLeft.right, rootRight.left, level + 1);
	}
}

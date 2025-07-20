package pratice.dfs;

// https://leetcode.com/problems/maximum-difference-between-node-and-ancestor/description/?envType=problem-list-v2&envId=depth-first-search
public class MaximumDifferenceBetweenNodeAndAncestor {
	public int maxAncestorDiff(TreeNode root) {
		int[] result = new int[] { 0 };

		dfs(root, result);

		return result[0];
	}

	public Pair dfs(TreeNode root, int[] result) {
		if (root.left == null && root.right == null)
			return new Pair(root.val, root.val);

		int minVal = root.val;
		int maxVal = root.val;
		if (root.left != null) {
			Pair subLeft = dfs(root.left, result);
			minVal = Math.min(minVal, subLeft.first);
			maxVal = Math.max(maxVal, subLeft.second);
		}

		if (root.right != null) {
			Pair subRight = dfs(root.right, result);
			minVal = Math.min(minVal, subRight.first);
			maxVal = Math.max(maxVal, subRight.second);
		}

		result[0] = Math.max(Math.abs(root.val - minVal), result[0]);
		result[0] = Math.max(Math.abs(root.val - maxVal), result[0]);

		return new Pair(minVal, maxVal);
	}

	class Pair {
		int first, second;

		Pair(int first, int second) {
			this.first = first;
			this.second = second;
		}
	}
}

package dfs;

// https://leetcode.com/problems/count-nodes-equal-to-average-of-subtree/?envType=problem-list-v2&envId=depth-first-search
public class AverageOfSubtree {
	public int averageOfSubtree(TreeNode root) {
		int[] result = new int[] { 0 };
		resolve(root, result);

		return result[0];
	}

	public int[] resolve(TreeNode root, int[] result) {
		if (root == null) {
			return new int[] { 0, 0 };
		}

		int[] left = resolve(root.left, result);
		int[] right = resolve(root.right, result);

		int sum = root.val + left[0] + right[0];
		int totalNode = 1 + left[1] + right[1];

		if (root.val == (int) sum / totalNode) {
			result[0]++;
		}

		return new int[] { sum, totalNode };
	}
}

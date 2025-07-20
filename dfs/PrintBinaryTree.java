package pratice.dfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// https://leetcode.com/problems/print-binary-tree/description/?envType=problem-list-v2&envId=depth-first-search
public class PrintBinaryTree {
	public List<List<String>> printTree(TreeNode root) {
		int height = findHeight(root, 0);

		int n = height + 1;
		int m = (int) Math.pow(2, height + 1) - 1;

		String[][] arr = new String[n][m];
		for (String[] ar : arr)
			Arrays.fill(ar, "");

		if (root != null) {
			int currRow = 0;
			int currCol = (m - 1) / 2;
			arr[currRow][currCol] = String.valueOf(root.val);
			dfs(root, arr, height, currRow, currCol);
		}

		List<List<String>> result = new ArrayList<>();
		for (String[] ls : arr) {
			List<String> list = new ArrayList<>();
			for (int i = 0; i < m; i++) {
				list.add(ls[i]);
			}
			result.add(list);
		}

		return result;
	}

	// Khi làm bài này tôi lại nảy ra ý tưởng dùng functional parameter
	// Sử dụng như nào đây
	public void dfs(TreeNode root, String[][] arr, int height, int currRow, int currCol) {
		if (root.left != null) {
			int nextRow = currRow + 1;
			int nextCol = currCol - (int) Math.pow(2, height - nextRow);
			arr[nextRow][nextCol] = String.valueOf(root.left.val);
			dfs(root.left, arr, height, nextRow, nextCol);
		}

		if (root.right != null) {
			int nextRow = currRow + 1;
			int nextCol = currCol + (int) Math.pow(2, height - nextRow);
			arr[nextRow][nextCol] = String.valueOf(root.right.val);
			dfs(root.right, arr, height, nextRow, nextCol);
		}
	}

	public int findHeight(TreeNode root, int depth) {
		if (root == null)
			return depth - 1;

		return Math.max(findHeight(root.left, depth + 1), findHeight(root.right, depth + 1));
	}
}

package dfs;

// https://leetcode.com/problems/pseudo-palindromic-paths-in-a-binary-tree/description/?envType=problem-list-v2&envId=breadth-first-search
public class PseudoPalindromicPaths {
	public int pseudoPalindromicPaths(TreeNode root) {
		if (root == null)
			return 0;

		int[] res = new int[] { 0 };
		int[] freq = new int[10];
		dfs(root, res, freq);
		return res[0];
	}

	public void dfs(TreeNode root, int[] res, int[] freq) {
		if (root == null)
			return;
		
		freq[root.val]++;
		if (root.left == null && root.right == null) {
			if (countOdd(freq) <= 1)
				res[0] += 1;
		} else {
			dfs(root.left, res, freq);
			dfs(root.right, res, freq);
		}
		freq[root.val]--;
	}

	// Có thể tối ưu hơn bằng cách sử dụng toán tử '^' và phép so sánh (a - 1) & a == 0.
	private int countOdd(int[] freq) {
		int cnt = 0;
		for (int val : freq) {
			if (val % 2 == 1)
				cnt++;
		}
		return cnt;
	}
}

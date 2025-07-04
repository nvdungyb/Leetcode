package pratice.dfs;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/binary-tree-paths/?envType=problem-list-v2&envId=depth-first-search
public class BinaryTreePaths {
	public List<String> binaryTreePaths(TreeNode root) {
		List<String> result = new ArrayList<>();

		findPaths(root, result, new ArrayList<String>());

		return result;
	}

	public void findPaths(TreeNode root, List<String> result, List<String> path) {
		if (root != null) {
			path.add(String.valueOf(root.val));

			if (root.left == null && root.right == null)
				result.add(String.join("->", path));
			else {
				findPaths(root.left, result, path);
				findPaths(root.right, result, path);
			}

			path.removeLast();
		}
	}
}

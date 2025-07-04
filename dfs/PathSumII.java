package pratice.dfs;

import java.util.ArrayList;
import java.util.List;

public class PathSumII {
	public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
		List<List<Integer>> result = new ArrayList<>();
		findPaths(root, result, new ArrayList<Integer>(), targetSum);

		return result;
	}

	public void findPaths(TreeNode node, List<List<Integer>> result, List<Integer> path, int targetSum) {
		if (node == null)
			return;

		path.add(node.val);
		if (node.val == targetSum && node.left == null && node.right == null) {
			result.add(List.copyOf(path));
		} else {
			findPaths(node.left, result, path, targetSum - node.val);
			findPaths(node.right, result, path, targetSum - node.val);
		}

		path.removeLast();
	}
}

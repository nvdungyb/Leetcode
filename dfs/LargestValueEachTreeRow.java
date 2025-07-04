package pratice.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/find-largest-value-in-each-tree-row/description/?envType=problem-list-v2&envId=depth-first-search
public class LargestValueEachTreeRow {
	public List<Integer> largestValues(TreeNode root) {
		Map<Integer, Integer> map = new HashMap<>();
		int[] maxDepth = new int[] { -1 };

		dfs(root, map, maxDepth, 0);

		List<Integer> result = new ArrayList<>();
		for (int i = 0; i <= maxDepth[0]; i++) {
			result.add(map.get(i));
		}
		return result;
	}

	public void dfs(TreeNode root, Map<Integer, Integer> map, int[] maxDepth, int depth) {
		if (root == null)
			return;

		maxDepth[0] = Math.max(maxDepth[0], depth);

		if (root.val >= map.getOrDefault(depth, Integer.MIN_VALUE))
			map.put(depth, root.val);

		dfs(root.left, map, maxDepth, depth + 1);
		dfs(root.right, map, maxDepth, depth + 1);
	}
}

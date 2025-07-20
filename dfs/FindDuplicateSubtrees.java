package pratice.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/find-duplicate-subtrees/description/?envType=problem-list-v2&envId=depth-first-search
public class FindDuplicateSubtrees {
	public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
		List<TreeNode> result = new ArrayList<>();
		Map<String, Integer> map = new HashMap<>();

		dfs(root, map, result);

		return result;
	}

	public String dfs(TreeNode root, Map<String, Integer> map, List<TreeNode> result) {
		if (root == null)
			return "#";

		String res = "";
		res += dfs(root.left, map, result) + "-";
		res += dfs(root.right, map, result) + "-";
		res += root.val;

		map.put(res, map.getOrDefault(res, 0) + 1);
		if (map.get(res) == 2) {
			result.add(root);
		}

		return res;
	}
}

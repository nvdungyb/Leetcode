package pratice.dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/delete-nodes-and-return-forest/description/?envType=problem-list-v2&envId=depth-first-search
public class DeleteNodesReturnForest {
	public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
		List<TreeNode> result = new ArrayList<>();
		Map<Integer, Boolean> map = new HashMap<>();
		for (int val : to_delete) {
			map.put(val, true);
		}

		dfs(root, null, map, result);

		return result;
	}

	public void dfs(TreeNode root, TreeNode parent, Map<Integer, Boolean> map, List<TreeNode> result) {
		if (root == null)
			return;

		if (map.getOrDefault(root.val, false)) {
			if (parent != null) {
				if (parent.left == root)
					parent.left = null;
				else
					parent.right = null;
			}

			if (root.left != null) {
				dfs(root.left, null, map, result);
			}
			if (root.right != null) {
				dfs(root.right, null, map, result);
			}
		} else {
			if (parent == null)
				result.add(root);

			dfs(root.left, root, map, result);
			dfs(root.right, root, map, result);
		}
	}
}

package dfs;

import java.util.HashMap;
import java.util.Map;

// https://leetcode.com/problems/create-binary-tree-from-descriptions/description/
public class CreateBinaryTreeFromDescriptions {
	public TreeNode createBinaryTree(int[][] descriptions) {
		Map<Integer, TreeNode> map = new HashMap<>();
		Map<TreeNode, TreeNode> parent = new HashMap<>();

		for (int[] desc : descriptions) {
			int u = desc[0];
			int v = desc[1];
			int pos = desc[2];

			map.putIfAbsent(u, new TreeNode(u));
			map.putIfAbsent(v, new TreeNode(v));

			TreeNode nodeU = map.get(u);
			TreeNode nodeV = map.get(v);
			if (pos == 1) {
				nodeU.left = nodeV;
			} else {
				nodeU.right = nodeV;
			}

			parent.put(nodeV, nodeU);
		}

		TreeNode root = null;
		TreeNode ans = map.get(descriptions[0][0]);
		while (ans != null) {
			root = ans;
			ans = parent.getOrDefault(ans, null);
		}

		return root;
	}
}

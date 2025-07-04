package pratice.dfs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversalReverse {
	public List<List<Integer>> levelOrderBottom(TreeNode root) {
		if (root == null)
			return List.of();

		List<List<Integer>> result = new ArrayList<>();
		Queue<TreeNode> que = new LinkedList<>();
		que.add(root);

		while (!que.isEmpty()) {
			int size = que.size();
			List<Integer> ans = new ArrayList<>();
			for (int i = 0; i < size; i++) {
				TreeNode top = que.poll();
				ans.add(top.val);
				if (top.left != null)
					que.add(top.left);
				if (top.right != null)
					que.add(top.right);
			}

			result.add(ans);
		}

		Collections.reverse(result);
		return result;
	}
}

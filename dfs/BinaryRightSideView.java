package pratice.dfs;

import java.util.ArrayList;
import java.util.List;

//https://leetcode.com/problems/binary-tree-right-side-view/description/?envType=problem-list-v2&envId=depth-first-search
public class BinaryRightSideView {
	public List<Integer> rightSideView(TreeNode root) {
		int[] maxDepth = new int[] { -1 };
		List<Integer> result = new ArrayList<>();
		dfs(root, result, maxDepth, new ArrayList<Integer>(), 0);
		return result;
	}

	public void dfs(TreeNode root, List<Integer> result, int[] maxDepth, List<Integer> container, int depth) {
		if (root == null) {
			result.addAll(container);
			container.clear();
			return;
		}

		if (depth > maxDepth[0]) {
			container.add(root.val);
			maxDepth[0] = depth;
		}

		dfs(root.right, result, maxDepth, container, depth + 1);
		dfs(root.left, result, maxDepth, container, depth + 1);
	}
}

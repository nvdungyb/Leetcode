package pratice.dfs;

import java.util.HashSet;
import java.util.Set;

public class TwoSum {
	public boolean findTarget(TreeNode root, int k) {
		Set<Integer> set = new HashSet<>();

		return dfs(root, set, k);
	}

	public boolean dfs(TreeNode root, Set<Integer> set, int k) {
		if (root == null)
			return false;

		int val = root.val;
		if (set.contains(k - val))
			return true;

		set.add(val);

		if (dfs(root.left, set, k) || dfs(root.right, set, k))
			return true;

		return false;
	}
}

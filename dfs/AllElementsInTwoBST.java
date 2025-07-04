package pratice.dfs;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/all-elements-in-two-binary-search-trees/description/?envType=problem-list-v2&envId=depth-first-search
public class AllElementsInTwoBST {
	// Todo: How to optimize this solution
	public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
		List<Integer> res1 = new ArrayList<>();
		List<Integer> res2 = new ArrayList<>();

		dfs(root1, res1);
		dfs(root2, res2);

		return mergeResult(res1, res2);
	}

	public List<Integer> mergeResult(List<Integer> list1, List<Integer> list2) {
		List<Integer> result = new ArrayList<>();

		int idx1 = 0;
		int idx2 = 0;
		while (idx1 < list1.size() && idx2 < list2.size()) {
			int val1 = list1.get(idx1);
			int val2 = list2.get(idx2);
			if (val1 < val2) {
				result.add(val1);
				idx1++;
			} else {
				result.add(val2);
				idx2++;
			}
		}

		if (idx1 < list1.size())
			result.addAll(list1.subList(idx1, list1.size()));

		if (idx2 < list2.size())
			result.addAll(list2.subList(idx2, list2.size()));

		return result;
	}

	public void dfs(TreeNode root, List<Integer> result) {
		if (root == null)
			return;

		dfs(root.left, result);
		result.add(root.val);
		dfs(root.right, result);
	}
}

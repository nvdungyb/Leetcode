package pratice.dfs;

import java.util.Arrays;
import java.util.HashMap;

// https://leetcode.com/problems/most-frequent-subtree-sum/?envType=problem-list-v2&envId=depth-first-search
public class MostFrequentSubtreeSum {
	public int[] findFrequentTreeSum(TreeNode root) {
		HashMap<Integer, Integer> map = new HashMap<>();
		
		dfs(root, map);

		int frequency = -1;
		for (int sum : map.keySet()) {
			frequency = Math.max(frequency, map.get(sum));
		}

		int idx = 0;
		int[] result = new int[1000];
		for (int sum : map.keySet()) {
			if (map.get(sum) == frequency)
				result[idx++] = sum;
		}

		return Arrays.copyOfRange(result, 0, idx);
	}

	public int dfs(TreeNode root, HashMap<Integer, Integer> map) {
		if (root == null)
			return 0;

		int sum = root.val;
		sum += dfs(root.left, map) + dfs(root.right, map);
		map.put(sum, map.getOrDefault(sum, 0) + 1);
		
		return sum;
	}
}

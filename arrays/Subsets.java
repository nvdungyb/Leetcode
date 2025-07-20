package pratice.arrays;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/subsets/description/?envType=problem-list-v2&envId=array
public class Subsets {
	public List<List<Integer>> subsets(int[] nums) {
		List<List<Integer>> result = new ArrayList<>();
		int n = nums.length;
		int[] isVisited = new int[n];
		dfs(nums, result, isVisited, 0);

		return result;
	}

	public void dfs(int[] nums, List<List<Integer>> result, int[] isVisited, int i) {
		if (i == nums.length) {
			List<Integer> list = new ArrayList<>();
			for (int j = 0; j < nums.length; j++) {
				if (isVisited[j] == 1)
					list.add(nums[j]);
			}

			result.add(list);
			return;
		}

		for (int j = 0; j <= 1; j++) {
			isVisited[i] = j;
			dfs(nums, result, isVisited, i + 1);
		}
	}
}

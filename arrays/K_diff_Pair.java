package pratice.arrays;

import java.util.Arrays;

// https://leetcode.com/problems/k-diff-pairs-in-an-array/description/
public class K_diff_Pair {
	
	// O(N log(N)), we can solve this problem in O(N) using HashMap
	public int findPairs(int[] nums, int k) {
		Arrays.sort(nums);

		int result = 0;
		for (int i = 0; i < nums.length; i++) {
			if (i == 0 || nums[i] != nums[i - 1]) {
				int target = nums[i] + k;
				if (isExists(nums, target, i + 1, nums.length - 1))
					result++;
			}
		}

		return result;
	}

	public boolean isExists(int[] nums, int target, int l, int r) {
		while (l <= r) {
			int mid = (l + r) / 2;
			if (nums[mid] == target)
				return true;
			else if (nums[mid] < target) {
				l = mid + 1;
			} else {
				r = mid - 1;
			}
		}
		return false;
	}
}

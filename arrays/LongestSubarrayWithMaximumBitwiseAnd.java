package arrays;

// https://leetcode.com/problems/longest-subarray-with-maximum-bitwise-and/description/?envType=daily-question&envId=2025-07-30
public class LongestSubarrayWithMaximumBitwiseAnd {
	public int longestSubarray(int[] nums) {
		int max = findMax(nums);

		int idx = 0;
		int result = 0;
		while (idx < nums.length) {
			if (nums[idx] == max) {
				int l = idx;
				while (idx < nums.length && nums[idx] == max) {
					idx++;
				}

				result = Math.max(result, idx - l);
			}

			idx++;
		}

		return result;
	}

	public int findMax(int[] nums) {
		int result = 0;
		for (int val : nums) {
			result = Math.max(result, val);
		}
		return result;
	}
}

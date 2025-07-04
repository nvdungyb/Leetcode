package pratice.sliding_window;

// https://leetcode.com/problems/minimum-size-subarray-sum/description/
public class MinimumSizeSubarraySum {
	public static int subArraySize(int[] nums, int target) {
		int result = nums.length + 1;
		int l = 0, r = 0;
		int ans = 0;

		while (r <= nums.length - 1) {
			ans += nums[r];

			while (l <= r && ans >= target) {
				result = Math.min(result, r - l + 1);
				ans -= nums[l];
				l++;
			}

			r++;
		}

		if (result == nums.length + 1)
			return 0;
		return result;
	}
}

package dfs;

// https://leetcode.com/problems/house-robber-ii/
public class HouseRobber_II {
	public int rob(int[] nums) {
		int len = nums.length;
		if (len == 1)
			return nums[0];
		if (len == 2)
			return Math.max(nums[0], nums[1]);

		// 0 -> n - 2
		int[] dp1 = new int[len];
		// 1 -> n - 1
		int[] dp2 = new int[len];

		dp1[0] = nums[0];
		dp1[1] = Math.max(dp1[0], nums[1]);
		for (int i = 2; i < len - 1; i++) {
			dp1[i] = Math.max(dp1[i - 1], dp1[i - 2] + nums[i]);
		}

		dp2[1] = nums[1];
		dp2[2] = Math.max(dp2[1], nums[2]);
		for (int i = 3; i < len; i++) {
			dp2[i] = Math.max(dp2[i - 1], dp2[i - 2] + nums[i]);
		}

		return Math.max(dp1[len - 2], dp2[len - 1]);
	}
}

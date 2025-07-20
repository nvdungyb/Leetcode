package pratice.dfs;

public class TargetSum {
	public static void main(String[] args) {
		int[] nums = new int[] { 1, 1, 1, 1, 1 };
		int target = 3;

		int result = findTargetSumWays(nums, target);
		System.out.println(result);
	}

	public static int findTargetSumWays(int[] nums, int target) {
		int[] result = new int[] { 0 };
		int[] ex = new int[] { 1, -1 };
		dfs(nums, result, target, ex, 0, 0);

		return result[0];
	}

	public static void dfs(int[] nums, int[] result, int target, int[] ex, int sum, int start) {
		if (start == nums.length) {
			if (sum == target)
				result[0]++;

			return;
		}

		for (int k : ex) {
			int total = sum + nums[start] * k;
			dfs(nums, result, target, ex, total, start + 1);
		}
	}
}

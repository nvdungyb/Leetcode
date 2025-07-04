package pratice;

public class Maximum_Subarray {
	public static int maxSubArray(int[] nums) {
		int result = nums[0];
		int total = nums[0];

		for (int i = 1; i < nums.length; i++) {
			total += nums[i];
			if (total < nums[i]) {
				total = nums[i];
			}

			result = Math.max(result, total);
		}

		return result;
	}

	public static void main(String[] args) {
		int[] nums = new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
		
		int result = maxSubArray(nums);
		System.out.println("Maximum subarray is : " + result);
	}
}

package arrays;

// https://leetcode.com/problems/jump-game-ii/description/?envType=problem-list-v2&envId=array
public class JumpGame_II {
	public static void main(String[] args) {
		int[] nums = new int[] { 2, 3, 1, 1, 4 };

		int result = minimumJump(nums);
		System.out.println("Number of jump to end : " + result);
	}

	private static int minimumJump(int[] nums) {
		// TODO Auto-generated method stub
		if (nums.length == 1)
			return 0;

		int maxDistance = 0;
		int cnt = 1;

		int stepLeft = nums[0];
		for (int i = 0; i < nums.length; i++) {
			maxDistance = Math.max(maxDistance, nums[i] + i);
			if (stepLeft == 0) {
				if (i == nums.length - 1)
					return cnt;
				else {
					stepLeft = maxDistance - i;
					cnt++;
				}
			}
			stepLeft--;
		}

		return cnt;
	}
}

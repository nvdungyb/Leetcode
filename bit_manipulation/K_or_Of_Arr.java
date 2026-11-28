package bit_manipulation;

// https://leetcode.com/problems/find-the-k-or-of-an-array/description/
public class K_or_Of_Arr {
	public int findKOr(int[] nums, int k) {
		int[] arr = new int[32];
		for (int val : nums) {
			for (int i = 0; i < 32; i++) {
				arr[i] += (val & 1);
				val >>= 1;
				if (val == 0)
					break;
			}
		}

		int result = 0;
		for (int i = 0; i < 32; i++) {
			if (arr[i] >= k)
				result |= (1 << i);
		}

		return result;
	}
}

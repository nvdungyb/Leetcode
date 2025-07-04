package pratice.sliding_window;

// https://leetcode.com/problems/max-consecutive-ones-iii/description/
public class MaxConsecutiveOnes {
	public static int longestOnes(int[] arr, int k) {
		int result = 0;

		int l = 0, r = 0;
		while (r < arr.length) {
			if (arr[r] == 0)
				k--;

			if (k >= 0)
				result = Math.max(result, r - l + 1);

			while (k < 0) {
				if (arr[l] == 0)
					k++;
				l++;
			}

			r++;
		}

		return result;
	}

	public static void main(String[] args) {
		int[] arr = new int[] { 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1 };
		int k = 3;

		int result = longestOnes(arr, k);
		System.out.println("Result %s".formatted(result));
	}
}

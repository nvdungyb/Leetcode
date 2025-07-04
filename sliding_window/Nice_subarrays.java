package pratice.sliding_window;

// https://leetcode.com/problems/count-number-of-nice-subarrays/
public class Nice_subarrays {
	public static void main(String[] args) {
		int[] nums = new int[] { 2, 2, 2, 1, 2, 2, 1, 2, 2, 2, 1 };
		int k = 2;

		int result = findNiceSubarrays(nums, k);
		System.out.printf("Number of subarrays is : %d", result);
	}

	private static int findNiceSubarrays(int[] nums, int k) {
		int totalSubarrays = 0;
		int leftPt = -1;
		int i = 0;

		while (i < nums.length) {
			if (nums[i] % 2 == 1) {
				k--;
			}

			if (k == 0) {
				int j = i + 1;
				while (j < nums.length && nums[j] % 2 == 0) {
					j++;
				}
				int evenCountRight = j - i;

				int evenCountLeft = 0;
				while (leftPt < i) {
					leftPt++;
					if (nums[leftPt] % 2 == 0) {
						evenCountLeft++;
					} else {
						k++;
						break;
					}
				}

				// Số lượng tích lũy += (số số chẵn bên trái + 1) x (số số lẻ bên phải + 1)
				totalSubarrays += (evenCountLeft + 1) * evenCountRight;
			}

			i++;
		}

		return totalSubarrays;
	}

	// very smart
	public static int numberOfSubarrays(int[] A, int k) {
		int res = 0, i = 0, count = 0, n = A.length;
		for (int j = 0; j < n; j++) {
			if (A[j] % 2 == 1) {
				--k;
				count = 0;
			}
			while (k == 0) {
				k += A[i++] & 1;
				++count;
			}
			res += count;
		}
		return res;
	}
}

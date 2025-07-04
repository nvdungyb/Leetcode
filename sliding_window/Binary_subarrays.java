package pratice.sliding_window;


// https://leetcode.com/problems/binary-subarrays-with-sum/description/
public class Binary_subarrays {
	public static void main(String[] args) {
		int[] arr = new int[] { 0, 0, 0, 0, 0, 0, 1, 0, 0, 0 };
		int k = 0;

		int result = binarySubarraysWithSum(arr, k);

		System.out.printf("Binary Subarrays With Sum : %d", result);
	}

	private static int binarySubarraysWithSum(int[] arr, int k) {
		// TODO Auto-generated method stub
		int totalSubarray = 0;
		int count = 0;
		int left = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 1) {
				k--;
				count = 0;
			}

			if (k <= 0) {
				while (k <= 0 && left <= i) {
					if (k == 0) {
						count++;
					}
					
					if (arr[left] == 1)
						k++;
					
					left++;
				}
			}

			totalSubarray += count;
		}

		return totalSubarray;
	}
}

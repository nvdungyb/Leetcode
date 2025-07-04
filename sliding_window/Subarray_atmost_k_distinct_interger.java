package pratice.sliding_window;

import java.util.HashMap;
import java.util.Map;

public class Subarray_atmost_k_distinct_interger {
	/*
	 * formula: result = atMost(k) - atMost(k - 1);
	 */

	public static void main(String[] args) {
		int[] arr = new int[] { 1, 2, 1, 3, 4 };
		int k = 3;

		int result = findResult(arr, k) - findResult(arr, k - 1);
		System.out.println("Total subarr with k distinct elemtent is : " + result);
	}

	private static int findResult(int[] arr, int k) {
		int res = 0;

		Map<Integer, Integer> map = new HashMap<>();
		int j = 0;
		for (int i = 0; i < arr.length; i++) {
			if (map.getOrDefault(arr[i], 0) == 0)
				k--;

			map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);

			while (k < 0) {
				map.put(arr[j], map.get(arr[j]) - 1);
				if (map.get(arr[j]) == 0)
					k++;
				j++;
			}

			res += i - j + 1;
		}

		return res;
	}
}

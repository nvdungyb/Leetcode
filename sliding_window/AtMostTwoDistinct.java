package pratice.sliding_window;

import java.util.HashMap;

public class AtMostTwoDistinct {
	public static int longestContinuousSubarrayAtMostTwoDistinctElements(int[] fruits) {
		int result = 0;
		HashMap<Integer, Integer> map = new HashMap<>();
		int k = 2;

		int l = 0, r = 0;
		while (r < fruits.length) {
			if (map.getOrDefault(fruits[r], 0) == 0)
				k--;

			map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1);

			if (k >= 0 && k <= 1)
				result = Math.max(result, r - l + 1);

			while (k < 0 && l <= r) {
				map.put(fruits[l], map.get(fruits[l]) - 1);
				if (map.get(fruits[l]) == 0) {
					k++;
				}
				l++;
			}

			r++;
		}

		// if entire array have only one distinct value. Merged to line 18.
//		if (k == 1)
//			return r - l;

		return result;
	}
}

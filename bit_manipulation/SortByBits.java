package bit_manipulation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class SortByBits {
	public int[] sortByBits(int[] arr) {
		Arrays.sort(arr);
		HashMap<Integer, List<Integer>> map = new HashMap<>();
		for (int val : arr) {
			map.computeIfAbsent(Integer.bitCount(val), k -> new ArrayList<Integer>()).add(val);
		}

		int[] result = new int[arr.length];
		int idx = -1;
		for (int i = 0; i < 32; i++) {
			List<Integer> list = map.getOrDefault(i, List.of());
			for (int val : list)
				result[++idx] = val;
		}

		return result;
	}

	public int countBit(int n) {
		int cnt = 0;
		while (n != 0) {
			if ((n & 1) == 1)
				cnt++;
			n >>>= 1;
		}
		return cnt;
	}
}

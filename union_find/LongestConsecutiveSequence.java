package pratice.union_find;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestConsecutiveSequence {
	public int longestConsecutive(int[] nums) {
		HashMap<Integer, Integer> parent = new HashMap<>();
		HashMap<Integer, Integer> size = new HashMap<>();
		Set<Integer> set = new HashSet<>();

		for (int val : nums) {
			set.add(val);
			parent.put(val, val);
			size.put(val, 1);
		}

		for (int val : nums) {
			if (set.contains(val - 1)) {
				union(val, val - 1, parent, size);
			}
		}

		int result = 0;
		for (int s : size.values()) {
			result = Math.max(result, s);
		}

		return result;
	}

	private int find(int x, Map<Integer, Integer> parent) {
		if (parent.get(x) != x) {
			parent.put(x, find(parent.get(x), parent));
		}
		return parent.get(x);
	}

	private void union(int x, int y, Map<Integer, Integer> parent, Map<Integer, Integer> size) {
		int px = find(x, parent);
		int py = find(y, parent);
		if (px != py) {
			parent.put(px, py);
			size.put(py, size.get(px) + size.get(py));
		}
	}

}

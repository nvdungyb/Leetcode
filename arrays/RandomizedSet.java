package arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class RandomizedSet {
	// kết hợp: HashMap và ArrayList
	private List<Integer> list;
	private Map<Integer, Integer> map;
	private final Random random;

	public RandomizedSet() {
		this.list = new ArrayList<>();
		this.map = new HashMap<>();
		this.random = new Random();
	}

	public boolean insert(int val) {
		if (map.containsKey(val)) {
			return false;
		}

		int listSize = list.size();
		map.put(val, listSize);
		list.add(val);

		return true;
	}

	// very smart: time complexity to delete value at end of the list is O(1), and at others position is O(N).
	public boolean remove(int val) {
		if (map.containsKey(val)) {
			int valIdx = map.get(val);
			int lastVal = list.get(list.size() - 1);

			list.set(valIdx, lastVal);
			map.put(lastVal, valIdx);

			list.removeLast();
			map.remove(val);
			return true;
		}
		return false;
	}

	public int getRandom() {
		int randIdx = random.nextInt(list.size());
		return list.get(randIdx);
	}
}

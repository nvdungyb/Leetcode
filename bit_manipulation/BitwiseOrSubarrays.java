package bit_manipulation;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

public class BitwiseOrSubarrays {
//	https://leetcode.com/problems/bitwise-ors-of-subarrays/description/?envType=daily-question&envId=2025-07-31

	public static int subarrayBitwiseORs(int[] arr) {
		Set<Integer> result = new HashSet<>();
		Set<Integer> current = new HashSet<>();

		for (int num : arr) {
			Set<Integer> next = new HashSet<>();
			next.add(num);
			for (int val : current) {
				next.add(val | num);
			}
			result.addAll(next);
			current = next;
		}

		return result.size();
	}

	// Optimize solution
	public int solution3(int[] arr) {
		Set<Integer> resultSet = new HashSet<Integer>();
		List<Integer> rollingAggregates = new LinkedList<>();
		for (int num : arr) {
			int previousValue = num;
			ListIterator<Integer> iterator = rollingAggregates.listIterator();
			while (iterator.hasNext()) {
				int rollingValue = iterator.next();
				int newValue = num | rollingValue;
				if (newValue != rollingValue) {
					iterator.set(newValue);
					resultSet.add(newValue);
					previousValue = newValue;
				} else if (previousValue == newValue) {
					iterator.remove();
				}
			}
			rollingAggregates.add(0, num);
			resultSet.add(num);
		}
		return resultSet.size();
	}
}

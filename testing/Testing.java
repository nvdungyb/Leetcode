package testing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Testing extends isPrime {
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

	public static void main(String[] args) {
		Map<Integer, Integer> map = new HashMap<>();
		map.keySet();
	
	}

}

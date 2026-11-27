package testing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MinimumSwapToSortedArray {
	public static void main(String[] args) {
		int[] arr = new int[] {10, 19, 6, 3, 5};
		
		Map<Integer, Integer> originalIdx = new HashMap<>();
		for(int i = 0; i < arr.length; i++) {
			originalIdx.put(arr[i], i);
		}
		
		boolean[] isSorted = new boolean[arr.length];
		int[] sorted = arr.clone();
		Arrays.sort(sorted);
		
		int res = 0;
		for(int i = 0; i < arr.length; i++) {
			if(sorted[i] != arr[i] && !isSorted[i]) {
				int cnt = 0;
				int j = i;
				while(!isSorted[j]) {
					cnt++;
					isSorted[j] = true;
					j = originalIdx.get(sorted[j]);
				}
				res += cnt - 1;
			}
		}
		
		System.out.println("Number swap to sorted array: " + res);
		
		test();
	}
	
	public static void test() {
		List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
		list.sort(Integer::compare);
		System.out.println(list);
	}
}

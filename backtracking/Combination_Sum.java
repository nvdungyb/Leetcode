package pratice.backtracking;

import java.util.ArrayList;
import java.util.List;

public class Combination_Sum {
	public static void main(String[] args) {
		int[] combination = new int[] { 2, 3, 6, 7 };

		List<List<Integer>> result = combinationSum(combination, 7);

		for (List<Integer> list : result) {
			System.out.println(list);
		}
	}

	public static List<List<Integer>> combinationSum(int[] candidates, int target) {
		List<Integer> ans = new ArrayList<>();
		List<List<Integer>> result = new ArrayList<>();
		findResult(candidates, target, 0, 0, ans, result);

		return result;
	}

	public static void findResult(int[] a, int target, int state, int sum, List<Integer> ans, List<List<Integer>> result) {
		for (int i = state; i < a.length; i++) {
			sum += a[i];
			ans.add(a[i]);

			if (sum == target) {
				result.add(new ArrayList<>(ans));
			} else if (sum < target) {
				findResult(a, target, i, sum, ans, result);
			}

			sum -= a[i];
			ans.removeLast();
		}
	}
}

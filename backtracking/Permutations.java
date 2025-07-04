package pratice.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//https://leetcode.com/problems/permutations/description/?envType=problem-list-v2&envId=array
public class Permutations {
	public static List<List<Integer>> permute(int[] nums) {
		List<Integer> arr = toList(nums);
		Arrays.sort(nums);

		List<List<Integer>> result = new ArrayList<>();
		while (!checkFinal(nums)) {
			result.add(toList(nums));
			gennext(nums);
		}
		result.add(toList(nums));

		return result;
	}

	public static void gennext(int[] arr) {
		int n = arr.length;
		int i = n - 2;
		while (arr[i] > arr[i + 1]) {
			i--;
		}

		int j = n - 1;
		while (arr[i] > arr[j]) {
			j--;
		}

		swap(arr, i, j);

		int l = i + 1;
		int r = n - 1;
		while (l < r) {
			swap(arr, l, r);
			l++;
			r--;
		}
	}

	public static void swap(int[] arr, int i, int j) {
		int tmp = arr[i];
		arr[i] = arr[j];
		arr[j] = tmp;
	}

	public static boolean checkFinal(int[] arr) {
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] < arr[i + 1])
				return false;
		}
		return true;
	}

	public static List<Integer> toList(int[] nums) {
		return Arrays.stream(nums).boxed().toList();
	}

	public static void main(String[] args) {
		int[] nums = new int[] { 1, 2, 3 };

		List<List<Integer>> result = permute(nums);
		for (List<Integer> x : result) {
			System.out.println(x);
		}
	}

	public List<List<Integer>> permute_Deque(int[] nums) {
		List<List<Integer>> result = new ArrayList<>();
		Arrays.sort(nums);
		boolean[] isVisisted = new boolean[nums.length];
		findResult(nums, result, isVisisted, new ArrayList<>());

		return result;
	}

	public void findResult(int[] nums, List<List<Integer>> result, boolean[] isVisited, ArrayList<Integer> ans) {
		if (ans.size() == nums.length)
			result.add(new ArrayList<>(ans));
		else {
			for (int i = 0; i < nums.length; i++) {
				if (!isVisited[i]) {
					isVisited[i] = true;
					ans.add(nums[i]);
					findResult(nums, result, isVisited, ans);
					ans.removeLast();
					isVisited[i] = false;
				}
			}
		}
	}
}

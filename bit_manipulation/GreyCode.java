package bit_manipulation;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GreyCode {
	private static List<Integer> findResult(int n) {
		List<String> list = new ArrayList<>(List.of("0", "1"));
		List<String> result = dfs(list, n, 1);

		return result.stream().map(ele -> Integer.parseInt(ele, 2)).toList();
	}

	private static List<String> dfs(List<String> list, int n, int len) {
		if (len == n + 1)
			return list;

		List<String> listRev = new ArrayList<>(list.reversed());
		list = list.stream().map(ele -> "0" + ele).collect(Collectors.toList());
		list.addAll(listRev.stream().map(ele -> "1" + ele).toList());

		return dfs(list, n, len + 1);
	}

	public static void main(String[] args) {
		int n = 4;
		List<Integer> result = findResult(n);

		System.out.println(result);
	}

	// Simple version

	public List<Integer> grayCode(int n) {
		List<Integer> result = new ArrayList<>();

		int total = 1 << n; // 2^n numbers

		for (int i = 0; i < total; i++) {
			result.add(i ^ (i >> 1)); // Gray code formula
		}

		return result;
	}
}

package pratice.dfs;

import java.util.ArrayList;
import java.util.List;

public class LexicographicalNumbers {
	public List<Integer> lexicalOrder(int n) {
		List<Integer> result = new ArrayList<>();

		findResult(result, 0, n);
		return result;
	}

	public void findResult(List<Integer> result, int val, int maxValue) {
		int ans = 10 * val;
		if (ans > maxValue)
			return;

		for (int i = 0; i <= 9; i++) {
			if (ans + i <= maxValue && (ans + i) != 0) {
				result.add(ans + i);
				findResult(result, ans + i, maxValue);
			}
		}
	}
}

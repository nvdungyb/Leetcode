package arrays;

// https://leetcode.com/problems/h-index/description/?envType=study-plan-v2&envId=top-interview-150
public class H_index {
	public int hIndex(int[] citations) {
		if (citations == null || citations.length == 0)
			return 0;

		int maxCitation = 0;
		for (int val : citations) {
			maxCitation = Math.max(maxCitation, val);
		}

		int[] count = new int[maxCitation + 2];
		for (int val : citations) {
			count[val]++;
		}

		int accumulated = 0;
		for (int i = maxCitation; i >= 0; i--) {
			accumulated += count[i];
			if (accumulated >= i) {
				return i;
			}
		}

		return 0;
	}
}

// Nếu trường hợp citations có nhiều phần tử (10^4) thì sử dụng sort cho hiệu quả.

package bit_manipulation;

// https://leetcode.com/problems/counting-bits/?envType=problem-list-v2&envId=bit-manipulation
public class CountingBit {
	public int[] countBits(int n) {
		int[] res = new int[n + 1];
		for (int i = 1; i <= n; i++) {
			int num = i;
			int cnt = 0;
			while (num > 0) {
				num &= (num - 1);
				cnt++;
			}

			res[i] = cnt;
		}

		return res;
	}
}

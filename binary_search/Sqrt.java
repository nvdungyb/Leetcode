package binary_search;

// https://leetcode.com/problems/sqrtx/?envType=problem-list-v2&envId=binary-search
public class Sqrt {
	public int mySqrt(int x) {
		int left = 0;
		int right = x;

		while (left <= right) {
			int mid = (left + right) / 2; 	// có thể gây tràn số nếu left + right > Integer.MAX_VALUE
			if ((long) mid * mid == x)
				return mid;
			else if ((long) mid * mid < x) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}

		return right;
	}
}

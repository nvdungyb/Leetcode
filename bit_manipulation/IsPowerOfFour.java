package bit_manipulation;

// https://leetcode.com/problems/power-of-four/submissions/1707311944/?envType=problem-list-v2&envId=bit-manipulation
public class IsPowerOfFour {
	public boolean isPowerOfFour(int n) {
		if (n <= 0)
			return false;

		// Only one bit 1
		if ((n & (n - 1)) != 0)
			return false;

		// Only xPos is even number
		int xPos = -1;
		while (n > 0) {
			xPos++;
			if ((n & 1) == 1)
				break;
			n >>= 1;
		}

		if (xPos % 2 != 0)
			return false;

		return true;
	}
}

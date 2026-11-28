package bit_manipulation;

// https://leetcode.com/problems/number-complement/?envType=problem-list-v2&envId=bit-manipulation
public class FindComplement {
	public int findComplement(int num) {
		int leadingZeros = Integer.numberOfLeadingZeros(num);
		int i = 0;
		while (i + leadingZeros < 32) {
			num ^= (1 << i);
			i++;
		}

		return num;
	}
}

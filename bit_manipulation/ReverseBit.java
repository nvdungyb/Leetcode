package bit_manipulation;

public class ReverseBit {
	public int reverseBits(int n) {
		int result = 0;
		for (int i = 0; i < 32; i++) {
			result <<= 1; 				// shift result left to make room
			result |= (n & 1); 			// add last bit of n to result
			n >>>= 1; 					// logical shift n right
		}
		return result;
	}
}

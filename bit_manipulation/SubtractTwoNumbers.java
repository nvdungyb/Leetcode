package bit_manipulation;

public class SubtractTwoNumbers {
	public int subtract(int a, int b) {
		return add(a, add(~b, 1));
	}

	public int add(int a, int b) {
		while (b != 0) {
			int carry = (a & b) << 1;
			a = a ^ b;
			b = carry;
		}
		return a;
	}
}

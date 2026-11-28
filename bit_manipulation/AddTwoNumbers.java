package bit_manipulation;

public class AddTwoNumbers {
	public int add(int a, int b) {
		while (b != 0) {
			int carry = (a & b) << 1; 	// phần nhớ
			a = a ^ b; 					// cộng không nhớ
			b = carry; 					// lặp lại với phần nhớ
		}
		return a;
	}
}

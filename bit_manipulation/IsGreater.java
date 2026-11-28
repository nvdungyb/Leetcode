package bit_manipulation;

public class IsGreater {
	public static int isGreater(int a, int b) {
		int minus = a - b;

		int signBit = (minus >> 31) & 1;
		switch (signBit) {
		case 1:
			return -1;				// if(a < b) return -1;
		case 0:						// if(a >= b) return a - b;
			return minus;
		}

		throw new RuntimeException("Invalid input");
//		return ~(minus >> 31) & 1;
	}

	public static void main(String[] args) {
		int a = 12;
		int b = 10;
		System.out.println(isGreater(a, b));
	}
}

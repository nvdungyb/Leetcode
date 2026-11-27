package testing;

public class Number {
	public int add(int a, int b) {
		return a + b;
	}

	public int add(int a, int b, int c) {
		return add(add(a, b), c);
	}
}

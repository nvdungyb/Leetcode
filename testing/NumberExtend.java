package testing;

public class NumberExtend extends Number {
	public int add(int[] arr) {
		int sum = 0;
		for (int val : arr)
			sum += val;
		return sum;
	}
}

package testing;

public class Pair implements Comparable<Pair> {
	public int a, b, c;

	public Pair(int a, int b, int c) {
		this.a = a;
		this.b = b;
		this.c = c;
	}

	@Override
	public int compareTo(Pair o) {
		return Integer.compare(c, o.c);
	}

	@Override
	public String toString() {
		return "Pair [a=" + a + ", b=" + b + ", c=" + c + "]";
	}

}

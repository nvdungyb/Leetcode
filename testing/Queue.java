package testing;

public class Queue {
	private int[] arr = new int[1000];
	private int top = -1;
	private int end = -1;

	public void add(int val) {
		if (top == -1)
			top = 0;
		arr[++end] = val;
	}

	public int poll() {
		if (top == -1 || top > end)
			throw new RuntimeException("Queue is empty");
		return arr[top++];
	}

	public int peek() {
		if (top == -1 || top > end)
			throw new RuntimeException("Queue is empty");
		return arr[top];
	}

	public boolean isEmpty() {
		if (top == -1 || top > end)
			return true;
		return false;
	}

	public int size() {
		if (top == -1 || top > end)
			return 0;
		return end - top + 1;
	}
}

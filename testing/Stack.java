package testing;

public class Stack {
	private int[] arr = new int[1000];
	private int top = -1;
	protected boolean isTrue = true;

	public void add(int val) {
		arr[++top] = val;
	}

	public int pop() {
		if (top < 0)
			throw new RuntimeException("Stack is empty");
		return arr[top--];
	}

	public int peek() {
		if (top < 0)
			throw new RuntimeException("Stack is empty");
		return arr[top];
	}

	public boolean isEmpty() {
		return top < 0 ? true : false;
	}

	public int size() {
		return top + 1;
	}
}

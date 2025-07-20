package pratice.arrays;

import java.util.Stack;

// https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/description/?envType=problem-list-v2&envId=array
public class RemoveDuplicateFromSortedArrays_Queue {
	public static int removeDuplicates(int[] nums) {
		Stack<Integer> st = new Stack<>();
		int cnt = 0;
		for (int val : nums) {
			if (st.isEmpty()) {
				st.add(val);
				cnt = 1;
			} else if ((!st.isEmpty() && val != st.peek())) {
				st.add(val);
				cnt = 1;
			} else if (cnt == 1) {
				st.add(val);
				cnt = 2;
			}
		}

		int size = st.size();
		for (int i = size - 1; i >= 0; i--) {
			nums[i] = st.pop();
		}

		return size;
	}

	public static void main(String[] args) {
		int[] arr = new int[] { 0, 1, 2, 2, 2, 2, 2, 3, 4, 4, 4 };
		System.out.println(removeDuplicates(arr));
	}
}

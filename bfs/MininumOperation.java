package bfs;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

// https://leetcode.com/problems/minimum-number-of-operations-to-make-x-and-y-equal/
public class MininumOperation {
	public int minimumOperationsToMakeEqual(int x, int y) {
		Queue<int[]> que = new LinkedList<>();
		que.add(new int[] { x, 0 });
		Set<Integer> st = new HashSet<>();
		while (!que.isEmpty()) {
			int[] top = que.poll();
			if (top[0] == y)
				return top[1];

			if (top[0] % 11 == 0 && !st.contains(top[0] / 11)) {
				que.add(new int[] { top[0] / 11, top[1] + 1 });
				st.add(top[0] / 11);
			}

			if (top[0] % 5 == 0 && !st.contains(top[0] / 5)) {
				que.add(new int[] { top[0] / 5, top[1] + 1 });
				st.add(top[0] / 5);
			}

			if (!st.contains(top[0] - 1)) {
				que.add(new int[] { top[0] - 1, top[1] + 1 });
				st.add(top[0] - 1);
			}

			if (!st.contains(top[0] + 1)) {
				que.add(new int[] { top[0] + 1, top[1] + 1 });
				st.add(top[0] + 1);
			}
		}

		return -1;
	}
}

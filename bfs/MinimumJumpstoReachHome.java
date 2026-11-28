package bfs;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

// https://leetcode.com/problems/minimum-jumps-to-reach-home/?envType=problem-list-v2&envId=breadth-first-search
public class MinimumJumpstoReachHome {
	public int minimumJumps(int[] forbidden, int a, int b, int c) {
		// ta có phương trình sau
		// ax - by = c
		// pt có nghiệm khi và chỉ khi c % gcd(a, b) == 0.

		int upperBound = Integer.max(Integer.max(findMax(forbidden), c) + a + b + 1, 3005);

		Set<Integer> st = new HashSet<>();
		for (int x : forbidden) {
			st.add(x);
		}

		// todo: để giải thích lý do tại sao cần mảng 2 chiều: thử demo a = 4, b = 3, c = 2; với mảng isVisited[].
		// visited[position][0] = visited via forward
		// visited[position][1] = visited via backward
		boolean[][] isVisited = new boolean[upperBound][2];
		Queue<Move> que = new LinkedList<>();
		que.add(new Move(0, false, 0));
		isVisited[0][0] = true;
		while (!que.isEmpty()) {
			Move mov = que.poll();

			if (mov.pos == c)
				return mov.step;

			int forwardPos = mov.pos + a;
			if (forwardPos < upperBound && !isVisited[(forwardPos)][0] && !st.contains(forwardPos)) {
				que.add(new Move(forwardPos, false, mov.step + 1));
				isVisited[forwardPos][0] = true;
			}

			int backwardPos = mov.pos - b;
			if (backwardPos >= 0 && !isVisited[backwardPos][1] && !mov.isBackward && !st.contains(backwardPos)) {
				que.add(new Move(backwardPos, true, mov.step + 1));
				isVisited[backwardPos][1] = true;
			}
		}

		return -1;
	}

	private int findMax(int[] arr) {
		int res = arr[0];
		for (int i = 0; i < arr.length; i++) {
			res = Integer.max(res, arr[i]);
		}
		return res;
	}

	public class Move {
		int pos;
		int step;
		boolean isBackward;

		Move(int pos, boolean isBackward, int step) {
			this.pos = pos;
			this.step = step;
			this.isBackward = isBackward;
		}
	}
}

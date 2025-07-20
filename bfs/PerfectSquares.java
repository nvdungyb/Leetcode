package pratice.bfs;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/perfect-squares/description/?envType=problem-list-v2&envId=breadth-first-search
public class PerfectSquares {
	class Pair {
		int val, step;

		Pair(int val, int step) {
			this.val = val;
			this.step = step;
		}
	}

	public int numSquares(int n) {
		Queue<Pair> que = new LinkedList<>();
		que.add(new Pair(n, 0));
		boolean[] isVisited = new boolean[n + 1];
		isVisited[n] = true;

		while (!que.isEmpty()) {
			Pair top = que.poll();
			int val = top.val;
			int step = top.step;

			if (val == 0)
				return step;

			for (int i = (int) Math.sqrt(val); i >= 1; i--) {
				if (!isVisited[val - i * i]) {
					que.add(new Pair(val - i * i, step + 1));
					isVisited[val - i * i] = true;
				}
			}
		}

		return 0;
	}
}

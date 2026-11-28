package bfs;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/coin-change/description/?envType=problem-list-v2&envId=breadth-first-search
public class CoinChange {
	public int coinChange(int[] coins, int amount) {
		return bfs(coins, amount);
	}

	private int bfs(int[] coins, int amount) {
		Queue<int[]> que = new LinkedList<>();
		boolean[] isVisited = new boolean[amount + 1];
		que.add(new int[] { 0, 0 });

		while (!que.isEmpty()) {
			int[] top = que.poll();
			if (top[0] == amount)
				return top[1];

			for (int coin : coins) {
				int nextVal = top[0] + coin;
				if (coin <= amount - top[0] && !isVisited[nextVal]) {		// coin can be max int, doing this to avoid overflow.
					que.add(new int[] { nextVal, top[1] + 1 });
					isVisited[nextVal] = true;
				}
			}
		}

		return -1;
	}
}

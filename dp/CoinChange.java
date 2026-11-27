package dp;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// https://leetcode.com/problems/coin-change/description/?envType=problem-list-v2&envId=breadth-first-search
public class CoinChange {
	public int coinChange(int[] coins, int amount) {
		if (amount == 0)
			return 0;

		Arrays.sort(coins);
		Map<Integer, Integer> map = new HashMap<>();
		for (int coin : coins) {
			map.put(coin, 1);
		}

		for (int i = coins[0]; i <= amount; i++) {
			for (int j = 0; j < coins.length; j++) {
				if (map.containsKey(i - coins[j])) {
					int firstValue = map.get(i - coins[j]);
					if (!map.containsKey(i) || map.get(i) > firstValue + 1) {
						map.put(i, firstValue + 1);
					}
				}
			}
		}

		if (map.containsKey(amount))
			return map.get(amount);
		return -1;
	}

	// Better version
	public int coinChange_better(int[] coins, int amount) {
		Arrays.sort(coins);
		int[] dp = new int[amount + 1];
		Arrays.fill(dp, -1);
		dp[0] = 0;

		for (int coin : coins) {
			if (coin <= amount)
				dp[coin] = 1;
		}

		for (int i = coins[0]; i <= amount; i++) {
			for (int j = 0; j < coins.length; j++) {
				if (coins[j] > i)
					break;

				if (dp[i - coins[j]] != -1) {
					if (dp[i] == -1 || dp[i] > dp[i - coins[j]] + 1) {
						dp[i] = dp[i - coins[j]] + 1;
					}
				}
			}
		}

		return dp[amount];
	}
}

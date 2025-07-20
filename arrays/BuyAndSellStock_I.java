package pratice.arrays;

import java.util.Stack;

public class BuyAndSellStock_I {
	public int maxProfit(int[] prices) {
		int profit = 0;
		Stack<Integer> st = new Stack<>();
		for (int i = prices.length - 1; i >= 0; i--) {
			if (!st.isEmpty()) {
				if (prices[i] > st.peek()) {
					while (!st.isEmpty() && prices[i] > st.peek()) {
						st.pop();
					}
					st.push(prices[i]);
				}

				profit = Math.max(profit, st.peek() - prices[i]);
			} else {
				st.push(prices[i]);
			}
		}

		return profit;
	}
}
	
package pratice.stack;

import java.util.Stack;

public class MaxProfit {
	public int maxProfit(int[] prices) {
		int profit = 0;
		Stack<Integer> st = new Stack<>();
		
		for (int i = prices.length - 1; i >= 0; i--) {
			if (!st.isEmpty()) {
				// stack hold the largest value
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

package pratice.arrays;

// https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/description/
public class BuyAndSellStockII {
	public int maxProfit(int[] prices) {
		int result = 0;
		int idx = 0;

		while (idx < prices.length) {
			int sellIdx = idx + 1;
			while (sellIdx < prices.length && prices[sellIdx] >= prices[idx]
					&& prices[sellIdx] >= prices[sellIdx - 1]) {
				sellIdx++;
			}

			result += prices[sellIdx - 1] - prices[idx];
			idx = sellIdx;
		}

		return result;
	}
}

class Solution {
    public int maxProfit(int[] prices, int fee) {
   int cash = 0;
        int hold = -prices[0];

        for (int i = 1; i < prices.length; i++) {

            int prevCash = cash;

            // Sell the stock
            cash = Math.max(cash, hold + prices[i] - fee);

            // Buy the stock
            hold = Math.max(hold, prevCash - prices[i]);
        }

        return cash;       
    }
}
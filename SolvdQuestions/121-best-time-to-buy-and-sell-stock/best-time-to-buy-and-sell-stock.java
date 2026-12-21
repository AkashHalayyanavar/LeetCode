class Solution {
    public int maxProfit(int[] prices) {
        
        int profit = 0;
        int maxProfit = 0;

        int prev = prices[0];

        for (int i=1; i<prices.length; i++) {
            if (prices[i] > prev) {
                profit = prices[i] - prev;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                prev = prices[i];
            }
        }

        return maxProfit;
    }
}
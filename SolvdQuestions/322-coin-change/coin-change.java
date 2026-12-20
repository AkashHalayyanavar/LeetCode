class Solution {

    int getMinCoins(int amount, int[] coins, int[] dp) {

        if (amount == 0)
            return 0;

        if (amount < 0)
            return -1;

        if (dp[amount] != -2)
            return dp[amount];

        int minCount = Integer.MAX_VALUE;
        for (int i=0; i<coins.length; i++) {

            // include the coin
            int res = getMinCoins(amount - coins[i], coins, dp);

            if (res>=0 && res < minCount)
                minCount = 1 + res;
        }

        dp[amount] = (minCount == Integer.MAX_VALUE) ? -1 : minCount;
        return minCount;
    }

    public int coinChange(int[] coins, int amount) {
        
        int[] dp = new int[amount+1];
        // Fill with default values
        Arrays.fill(dp, -2);
 
        int res = getMinCoins(amount, coins, dp);

        return (res == Integer.MAX_VALUE) ? -1 : res;

    }
}

class Solution {

    public int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        // Fill the array with a large value
        for (int i = 0; i <= amount; i++) {
            dp[i] = amount + 1;
        }

        // Amount 0 needs 0 coins
        dp[0] = 0;

        // Check every amount
        for (int i = 1; i <= amount; i++) {

            // Try every coin
            for (int j = 0; j < coins.length; j++) {

                if (i >= coins[j]) {

                    dp[i] = Math.min(dp[i],
                                     dp[i - coins[j]] + 1);
                }
            }
        }

        // Check if amount is possible
        if (dp[amount] == amount + 1) {
            return -1;
        }

        return dp[amount];
    }
}

class Solution {
    public int change(int amount, int[] coins) {
        
        int[] dp = new int[amount + 1];
        dp[0] = 1;

        for(int i = 0; i < coins.length; i++){
            for(int c = coins[i]; c <= amount; c++){
                int take = dp[c-coins[i]];
                int not = dp[c];

                dp[c] = take + not;
            }
        }

        return dp[amount];
    }
}
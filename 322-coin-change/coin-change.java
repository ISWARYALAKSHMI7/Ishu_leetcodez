class Solution {
    public int coinChange(int[] coins, int amount) {
        
        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+1);
        dp[0] = 0;

        if(amount == 0){
            return 0;
        }

        for(int i = 0; i < coins.length; i++){
            for(int c = coins[i]; c <= amount; c++){
                int take = 1 + dp[c - coins[i]];
                int not = dp[c];

                dp[c] = Math.min(take, not);
            }
        }

        return dp[amount] > amount ? -1: dp[amount];

    }
}
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        
        int totsum = 0;
        for(int n: nums){
            totsum += n;
        }
        if(Math.abs(target) > totsum){
            return 0;
        }
        int req = (totsum + target) / 2;
        if((totsum + target) % 2 != 0) return 0;

        int[] dp = new int[req + 1];
        dp[0] = 1;

        for(int i = 0; i < nums.length; i++){
            for(int t = req; t >= nums[i]; t--){

                dp[t] = dp[t] + dp[t - nums[i]];

            }
        }
        
        return dp[req];

    }
}
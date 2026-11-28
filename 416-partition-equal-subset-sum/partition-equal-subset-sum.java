class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;

        int sum = 0;
        for(int m: nums){
            sum += m;
        }
        if (sum % 2 != 0) {
            return false;
        }

        boolean[] dp = new boolean[sum+1];
        dp[0] = true;

        int t = sum/2;

        if(sum%2 == 0){
            for(int i = 0; i < n; i++){
                for(int target = t; target >= nums[i]; target--){
                    boolean not = dp[target];
                    boolean take = false;
                    if(target >= nums[i]){
                        take = dp[target-nums[i]];
                    }
                    dp[target] = (take || not);
                }
            }
        }

        return dp[t];

    }
}
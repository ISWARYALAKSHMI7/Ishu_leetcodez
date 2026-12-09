class Solution {
    public int longestOnes(int[] nums, int k) {

        int left = 0;
        int right = 0;
        int hero = 0;
        int max = 0;

        while(right < nums.length){

            if(nums[right] == 0){
                hero++;
            }

            while(hero > k){
                if(nums[left] == 0){
                    hero--;
                }
                left++;
            }

            int size = right - left + 1;
            max = Math.max(max, size);

            right++;

            }

            return max;
        
    }
}
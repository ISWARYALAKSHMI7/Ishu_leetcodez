class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int prefix = 0;
        int count = 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);

        for(int n: nums){

            prefix += n;
            int needed = prefix - k;

            count += map.getOrDefault(needed, 0);   

            map.put(prefix, map.getOrDefault(prefix, 0) + 1);

        }

        return count;

    }
}
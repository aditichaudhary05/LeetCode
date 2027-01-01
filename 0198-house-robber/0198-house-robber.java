class Solution {
    public int rob(int[] nums) {

        //TABULATION CODE:
        // if(nums.length == 1) return nums[0];
        // int[] dp=new int[nums.length];
        // dp[0] = nums[0];
        // dp[1] = Math.max(nums[0], nums[1]);
        // for(int i=2; i<nums.length; i++){
        //     dp[i] = Math.max(nums[i] + dp[i-2], dp[i-1]);
        // }
        // return dp[nums.length - 1];

        // SPACE OPTIMIZATION CODE:
        int n = nums.length;

        if(n == 1) return nums[0];

        int prev = Math.max(nums[0], nums[1]);
        int prev2 = nums[0];

        for(int i = 2; i < n; i++) {
            int curr = Math.max(nums[i] + prev2, prev);

            prev2 = prev;
            prev = curr;
        }

        return prev;
    
    }
}
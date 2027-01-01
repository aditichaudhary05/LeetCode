class Solution {
    public int climbStairs(int n) {
        // MEMOIZATION APPROACH:
        // int[] dp = new int[n + 1];

        // dp[0] = 1;
        // dp[1] = 1;

        // for(int i = 2; i <= n; i++) {
        //     dp[i] = dp[i-1] + dp[i-2];
        // }

        // return dp[n];

        //SPACE OPTIMIZATION:
        if(n <= 2) return n;

        int prev = 2;
        int prev2 = 1;

        for(int i = 3; i <= n; i++) {
            int curr = prev + prev2;
            prev2 = prev;
            prev = curr;
        }

        return prev;
    }
}
class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int len = cost.length;

        int[] dp = new int[len + 1];

        dp[0] = 0;   // si parte gratis dal gradino 0
        dp[1] = 0;   // o gratis dal gradino 1

        for (int i = 2; i <= len; i++) {
            int daUnoSotto = dp[i - 1] + cost[i - 1];   
            int daDueSotto = dp[i - 2] + cost[i - 2];   
            dp[i] = Math.min(daUnoSotto, daDueSotto);
        }

        return dp[len];
    }
}
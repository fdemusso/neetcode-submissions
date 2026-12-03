class Solution {
    public int climbStairs(int n) {

        if (n <= 0) return 0;
        if (n == 1) return 1;
        if (n == 2) return 2;

        int[][] memo = new int[n][];
        memo[0] = new int[]{1, 1};
        memo[1] = new int[]{2, 2};

        for (int step = 3; step <= n; step++){

            if (n < 3) return memo[n-1][1];

            int num = memo[step-2][1] + memo[step-3][1];
            memo[step - 1] = new int[]{step, num};

        }
        
        return memo[n -1][1];
    }
}

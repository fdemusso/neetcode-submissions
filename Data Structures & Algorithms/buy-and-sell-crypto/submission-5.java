class Solution {
    public int maxProfit(int[] prices) {

        int minSoFar = Integer.MAX_VALUE, best = 0;

        for (int right = 0; right < prices.length; right++){

            minSoFar = Math.min(minSoFar, prices[right]);

            best = Math.max(best, prices[right] - minSoFar);

        }
        return best;
        
    }
}

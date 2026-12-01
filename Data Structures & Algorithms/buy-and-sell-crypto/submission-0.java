class Solution {
    public int maxProfit(int[] prices) {

        int left = 0 , minSoFar = Integer.MAX_VALUE, best = 0;

        for (int right = 0; right < prices.length; right++){

            minSoFar = Math.min(minSoFar, prices[right]);

            if (best < prices[right]- minSoFar){

                best = prices[right]- minSoFar;


            }



     
        }
        return best;
        
    }
}

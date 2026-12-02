class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int lo = 1;  
        int max = Integer.MIN_VALUE;      

        for (int i = 0; i < piles.length ; i++){

            if (max < piles[i]) max = piles[i];

        }

        while (lo < max) {
            int mid = lo + (max - lo) / 2; 
            if (check(piles, h, mid)) {
                max = mid;                 
            } else {
                lo = mid + 1;             
            }
        }
        return lo;                        

        
        
    }

    boolean check(int[] piles, int target, int k){

        long counter = 0;

        for (int i = 0; i < piles.length ; i++){

            counter = counter + (piles[i] + k - 1) / k;

        }

        return counter <= target;


    }

}

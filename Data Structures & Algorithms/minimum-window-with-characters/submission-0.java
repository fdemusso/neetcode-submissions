class Solution {
    public String minWindow(String s, String t) {

        final int ASCII_LEN = 128;
        
        int[] need = new int[ASCII_LEN];
        int[] have = new int[ASCII_LEN];
        int required = 0;
        int formed = 0;
        int left = 0, bestStart = 0;
        int best = Integer.MAX_VALUE;


        for (int i = 0 ; i < t.length(); i++){

            if (need[t.charAt(i)] == 0){
                required++;
            }

            need[t.charAt(i)]++;
        }

        for (int right = 0; right < s.length(); right++){

            
            have[s.charAt(right)]++;
            if (need[s.charAt(right)] > 0 && have[s.charAt(right)] == need[s.charAt(right)]){
                formed++;
            }

            while(formed == required){

                if (right - left + 1 < best) {
                    best = right - left + 1;
                    bestStart = left;
                }

                if (need[s.charAt(left)] > 0 && have[s.charAt(left)] == need[s.charAt(left)]){
                    formed--;
                }
                

                have[s.charAt(left)]--;

                
                left++;
            }

        }

        return best == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + best);


    }
}

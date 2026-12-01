class Solution {
    public int lengthOfLongestSubstring(String s) {

        int left = 0, best = 0;
        int[] visited = new int[128];

        for (int right = 0; right < s.length(); right ++){

            visited[s.charAt(right)]++;

            while(visited[s.charAt(right)] > 1){

                visited[s.charAt(left)]--;
                left++;

            }

            best = Math.max(best, right - left + 1); 



        }

    return best;
        
    }
}

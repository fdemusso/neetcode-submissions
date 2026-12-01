class Solution {
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            char value = Character.toLowerCase(s.charAt(left));
            char target = Character.toLowerCase(s.charAt(right));

            if (!Character.isLetterOrDigit(value)) {
                left++;                  
            } else if (!Character.isLetterOrDigit(target)) {
                right--;                
            } else if (value != target) {
                return false;            
            } else {
                left++;                  
                right--;
            }
        }
        return true;
    }
}
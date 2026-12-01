class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;

        while (left < right) {
            int value = numbers[left] + numbers[right];

            if (value == target) {
                int[] result = {left + 1, right + 1};   
                return result;
            } else if (value < target) {
                left++;
            } else {
                right--;
            }
        }
        return null;   
    }
}
class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] result = new int[n];

        left[0] = 1;        
        right[n - 1] = 1;   


        for (int k = 1; k < n; k++) left[k] = left[k - 1] * nums[k - 1];


        for (int k = n - 2; k >= 0; k--) right[k] = right[k + 1] * nums[k + 1];

        for (int i = 0; i < n; i++){
            result[i] = left[i] * right[i];
        }

        return result;
    }
}
class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> visited = new HashMap<>();

        for (int i = 0 ; i < nums.length; i++){
            
            int wanted = target - nums[i];

            if (visited.containsKey(wanted)){
                return new int[]{visited.get(wanted),i};
            }

            visited.put(nums[i],i);

        }
        return null;
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        List<Integer>[] buckets = new List[nums.length+1];
        Map<Integer,Integer> freq = new HashMap<>();

        for (int n : nums) freq.merge(n, 1, Integer::sum);

        for (Map.Entry<Integer,Integer> e : freq.entrySet()){
            int f = e.getValue();
            if (buckets[f]==null) buckets[f] = new ArrayList<>();
            buckets[f].add(e.getKey());
        }

        int[] result = new int[k];                   
        int count = 0;               

        for (int i = buckets.length - 1; i >= 1 && count < k; i--) {
            if (buckets[i] == null) continue;      
            for (int num : buckets[i]) {
                if (count == k) break;             
                result[count++] = num;
            }
        }
        return result; 

    }
}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> groups = new HashMap<>();

        for (String item : strs) {
            String key = canonica(item);       

            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(item);
        }
        return new ArrayList<>(groups.values());

        
    }

    private String canonica(String s){
        char[] c = s.toCharArray();
        Arrays.sort(c);
        String ord = new String(c);
        return ord;
    }
}

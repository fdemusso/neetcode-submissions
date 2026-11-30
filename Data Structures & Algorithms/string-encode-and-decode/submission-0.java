class Solution {


    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            // find next #
            int j = str.indexOf('#', i);
            
            // read number
            int len = Integer.parseInt(str.substring(i, j));
            
            // get len c
            String parola = str.substring(j + 1, j + 1 + len);
            res.add(parola);
            
            // move pointer
            i = j + 1 + len;
        }

        return res;
    }
}

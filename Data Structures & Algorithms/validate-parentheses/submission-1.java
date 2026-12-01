class Solution {
    public boolean isValid(String s) {

        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> openFor = Map.of(')', '(', ']', '[', '}', '{');

        for (int i = 0; i < s.length();  i++){

            if (openFor.containsKey(s.charAt(i))) {

                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (top != openFor.get(s.charAt(i))) return false;

                
                
            } else {
                stack.push(s.charAt(i));
            }




        }
        
        if (stack.isEmpty()) return true;

        return false;

    }
}

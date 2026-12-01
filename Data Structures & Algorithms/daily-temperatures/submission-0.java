class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;
        int[] risposta = new int[n];                
        Deque<Integer> stack = new ArrayDeque<>();  

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {   
                int j = stack.pop();                
                risposta[j] = i - j;
            }
        stack.push(i);                          
        }

        return risposta;
        
    }
}

class MinStack {

    private Deque<int[]> stack;

    public MinStack() {

        stack = new ArrayDeque<>();
        
    }
    
    public void push(int val) {

        if (!stack.isEmpty()){
            int current = stack.peek()[1];
            int[] data = {val , Math.min(val, current)};
            stack.push(data);
        }
        else{
            stack.push(new int[]{val,val});
        }
        
    }
    
    public void pop() {
        stack.pop();
        
    }
    
    public int top() {
        return stack.peek()[0];
        
    }
    
    public int getMin() {
        return stack.peek()[1];
    }
}

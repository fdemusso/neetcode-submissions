class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();


        for (String str : tokens){

            if (str.length() > 1 || Character.isDigit(str.charAt(0))) {
                int num = Integer.parseInt(str);
                stack.push(num);

            } else{

                char c = str.charAt(0);
                int val2 = stack.pop();
                int val1 = stack.pop();
                int evaluation  = 0;
                switch (c){

                    case '+' -> evaluation = evaluation + (val1 + val2);
                    case '-' -> evaluation = evaluation + (val1 - val2);
                    case '*' -> evaluation = evaluation + (val1 * val2);
                    case '/' -> evaluation = evaluation + (val1 / val2);

                }
                stack.push(evaluation);

            }



        }
        return stack.pop();
        
    }
}

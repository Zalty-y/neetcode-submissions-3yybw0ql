class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> eval = new Stack<>();

        for (String s : tokens) {
            int i1;
            int i2;
            switch (s) {
                case "+":
                    i2 = eval.pop();
                    i1 = eval.pop();
                    eval.push(i1 + i2);
                    break;
                case "-":
                    i2 = eval.pop();
                    i1 = eval.pop();
                    eval.push(i1 - i2);
                    break;
                case "*":
                    i2 = eval.pop();
                    i1 = eval.pop();
                    eval.push(i1 * i2);
                    break;
                case "/":
                    i2 = eval.pop();
                    i1 = eval.pop();
                    eval.push(i1 / i2);
                    break;
                default:
                    eval.push(Integer.parseInt(s));
                    break;
            }
        }
        return eval.pop();
    }
}

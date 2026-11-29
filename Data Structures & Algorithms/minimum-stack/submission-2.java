class MinStack {
    private Stack<int[]> stack = new Stack<>();

    public MinStack() {
        this.stack = new Stack<>();
    }
    
    public void push(int val) {
        int min = val;
        if (!stack.empty()) {
            min = Math.min(min, getMin());
        }
        stack.push(new int[] { val, min });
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

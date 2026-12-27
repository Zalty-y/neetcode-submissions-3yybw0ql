class MinStack {
    private Stack<Integer> values;
    private Stack<Integer> mins;

    public MinStack() {
        values = new Stack<>();
        mins = new Stack<>();
    }
    
    public void push(int val) {
        if (mins.isEmpty() || !values.isEmpty() && val <= mins.peek()) {
            mins.push(val);
        }
        values.push(val);
    }
    
    public void pop() {
        int val = values.pop();
        if (val == mins.peek()) {
            mins.pop();
        }
    }
    
    public int top() {
        return values.peek();
    }
    
    public int getMin() {
        return mins.peek();
    }
}

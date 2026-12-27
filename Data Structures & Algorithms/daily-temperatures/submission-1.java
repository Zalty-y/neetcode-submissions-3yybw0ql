class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> pend = new Stack<>();
        int n = temperatures.length;
        int[] answer = new int[n];
        for (int i = 0; i < n; i++) {
            int curr = temperatures[i];

            while (!pend.isEmpty() && temperatures[pend.peek()] < curr) {
                int prev = pend.pop();
                answer[prev] = i - prev;
            }

            pend.push(i);
        }

        return answer;
    }
}

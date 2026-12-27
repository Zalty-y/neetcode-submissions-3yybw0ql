class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] prevSmaller = new int[n];
        int[] nextSmaller = new int[n];
        int answer = 0;

        Stack<Integer> pend = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!pend.isEmpty() && heights[i] < heights[pend.peek()]) {
                int j = pend.pop();
                nextSmaller[j] = i - j;
            }
            if (i == n) {
                nextSmaller[i] = 1;
            } else {
                pend.push(i);
            }
        }

        while (!pend.isEmpty()) {
            int i = pend.pop();
            nextSmaller[i] = n - i;
        }

        for (int i = n - 1; i >= 0; i--) {
            while (!pend.isEmpty() && heights[i] < heights[pend.peek()]) {
                int j = pend.pop();
                prevSmaller[j] = j - i;
            }
            if (i == 0) {
                prevSmaller[i] = 1;
            } else {
                pend.push(i);
            }
        }

        while (!pend.isEmpty()) {
            int i = pend.pop();
            prevSmaller[i] = i + 1;
        }

        for (int i = 0; i < n; i++) {
            int curr = heights[i];
            // int l = curr * prevSmaller[i];
            // int r = curr * nextSmaller[i];
            // int both = curr * Math.min(prevSmaller[i], nextSmaller[i]);
            // int max = Math.max(l, Math.max(r, both));

            int area = curr * (prevSmaller[i] + nextSmaller[i] - 1);
            answer = Math.max(answer, area);
        }

        return answer;
    }
}

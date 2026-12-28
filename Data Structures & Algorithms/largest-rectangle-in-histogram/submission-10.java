class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] width = new int[n];
        int answer = 0;

        Stack<Integer> pend = new Stack<>();
        for (int i = 0; i <= n; i++) {
            while (!pend.isEmpty() && (i == n || heights[i] < heights[pend.peek()])) {
                int j = pend.pop();
                if (i < n) width[i] = i - j + width[j];
                width[j] += i - j;
                answer = Math.max(answer, width[j] * heights[j]);
            }

            if (i < n) pend.push(i);
        }

        return answer;
    }
}

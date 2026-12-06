class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int l = 0;
        int answer = 0;

        for (int i = 1; i < n; i++) {
            if (prices[l] > prices[i]) {
                l = i;
            } else {
                answer = Math.max(answer, prices[i] - prices[l]);
            }
        }

        return answer;
    }
}

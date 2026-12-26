class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        Deque<Integer> maxCandidates = new ArrayDeque<>();

        int l = 0;
        for (int r = 0; r < n; r++) {
            int curr = nums[r];
            while (!maxCandidates.isEmpty() && maxCandidates.peekLast() < curr) {
                maxCandidates.pollLast();
            }
            maxCandidates.offerLast(curr);

            if (r - l + 1 < k) {
                continue;
            }

            int max = maxCandidates.peekFirst();
            ans[r-k+1] = max;

            if (max == nums[l]) {
                maxCandidates.pollFirst();
            }

            l++;
        }

        return ans;
    }
}

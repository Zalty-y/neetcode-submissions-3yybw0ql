class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 0, r = Arrays.stream(piles).max().getAsInt();
        while (l < r) {
            int m = l + (r - l) / 2;
            if (canEatInTime(piles, h, m)) {
                r = m;
            } else {
                l = m + 1;
            }
        }

        return l;
    }

    private boolean canEatInTime(int[] piles, int h, int rate) {
        for (int pile : piles) {
            h -= Math.ceil((double) pile / rate);
            if (h < 0) {
                return false;
            }
        }

        return true;
    }
}

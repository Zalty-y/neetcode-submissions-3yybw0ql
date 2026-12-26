class Solution {
    public String minWindow(String s, String t) {
        int n = s.length(), m = t.length();
        if (n < m) {
            return "";
        }

        Map<Character, Integer> tChars = new HashMap<>();
        for (char c : t.toCharArray()) {
            tChars.merge(c, 1, Integer::sum);
        }

        int[] answerIdx = new int[] { Integer.MIN_VALUE, -1 };
        int target = tChars.size();
        int matches = 0;
        Map<Character, Integer> sChars = new HashMap<>();
        int l = 0, r = 0;
        while (r < n) {
            char curr = s.charAt(r);
            if (tChars.containsKey(curr)) {
                sChars.merge(curr, 1, Integer::sum);
                if (sChars.get(curr).equals(tChars.get(curr))) {
                    matches++;
                }
            }

            while (matches == target) {
                if (r - l < answerIdx[1] - answerIdx[0]) {
                    answerIdx[0] = l;
                    answerIdx[1] = r;
                }

                curr = s.charAt(l);
                if (sChars.containsKey(curr)) {
                    sChars.compute(curr, (k, v) -> v - 1);
                    if (sChars.get(curr) < tChars.get(curr)) {
                        matches--;
                    }
                }
                l++;
            }
            r++;
        }
        
        if (answerIdx[1] == -1) {
            return "";
        }

        return s.substring(answerIdx[0], answerIdx[1] + 1);
    }
}

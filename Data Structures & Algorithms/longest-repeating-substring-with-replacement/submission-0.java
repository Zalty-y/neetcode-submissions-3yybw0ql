class Solution {
    public int characterReplacement(String s, int k) {
        if (s == null) {
            return 0;
        }

        int n = s.length();
        if (n <= k) {
            return n;
        }

        int answer = 0;
        HashMap<Character, Integer> counts = new HashMap<>();
        int l = 0;
        int maxFreq = 0;
        for (int r = 0; r < n; r++) {
            counts.putIfAbsent(s.charAt(r), 0);
            char rightChar = s.charAt(r);
            int rightCharCount = counts.get(rightChar);
            counts.replace(rightChar, rightCharCount + 1);
            maxFreq = Math.max(maxFreq, rightCharCount + 1);

            while (maxFreq + k < r - l + 1) {
                char leftChar = s.charAt(l);
                int leftCharCount = counts.get(leftChar);
                counts.replace(leftChar, leftCharCount - 1);
                l++;
            }

            answer = Math.max(answer, r-l+1);
        }

        return answer;
    }
}

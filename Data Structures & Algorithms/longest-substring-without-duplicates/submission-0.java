class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null) {
            return 0;
        }

        int n = s.length();
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        int answer = 0;
        int l = 0, r = 0;
        Set<Character> windowChars = new HashSet<Character>();

        while (r != n) {
            while (r < n && !windowChars.contains(s.charAt(r))) {
                windowChars.add(s.charAt(r));
                r++;
            }
            answer = Math.max(answer, windowChars.size());
            while (r < n && l < r && windowChars.contains(s.charAt(r))) {
                windowChars.remove(s.charAt(l));
                l++;
            }
        }

        return answer;
    }
}

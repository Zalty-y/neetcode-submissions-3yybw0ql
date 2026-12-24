class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if (m < n || n == 0 || m == 0) {
            return false;
        }

        int offset = 'a';
        int[] s1Chars = new int[26];
        for (char c : s1.toCharArray()) {
            s1Chars[c - offset]++;
        }

        int l = 0, r = 0;
        int[] s2Chars = new int[26];
        while (r < n) {
            char c = s2.charAt(r);
            s2Chars[c - offset]++;
            r++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Chars[i] == s2Chars[i]) {
                matches++;
            }
        }

        while (r < m) {
            if (matches == 26) {
                return true;
            }

            int lChar = s2.charAt(l) - offset;
            if (s1Chars[lChar] == s2Chars[lChar]) {
                matches--;
            }
            s2Chars[lChar]--;
            if (s1Chars[lChar] == s2Chars[lChar]) {
                matches++;
            }
            l++;

            int rChar = s2.charAt(r) - offset;
            if (s1Chars[rChar] == s2Chars[rChar]) {
                matches--;
            } 
            s2Chars[rChar]++;
            if (s1Chars[rChar] == s2Chars[rChar]) {
                matches++;
            }
            r++;
        }

        return matches == 26;
    }
}

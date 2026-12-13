class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) need.merge(c, 1, Integer::sum);

        Map<Character, Integer> win = new HashMap<>();
        int formed = 0, l = 0;
        String answer = "";

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            win.merge(c, 1, Integer::sum);
            if (need.containsKey(c) && win.get(c).intValue() == need.get(c).intValue()) {
                formed++;
            }

            while (formed == need.size()) {
                if (answer.isEmpty() || r - l + 1 < answer.length()) {
                    answer = s.substring(l, r + 1);
                }
                char lc = s.charAt(l);
                win.merge(lc, -1, Integer::sum);
                if (need.containsKey(lc) && win.get(lc).intValue() < need.get(lc).intValue()) {
                    formed--;
            }
                l++;
            }
        }
        return answer;
    }
}
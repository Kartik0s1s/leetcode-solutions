class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int p0 = 0;
        int p1 = 0;

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);

            if (p1 < n && s.charAt(p1) == ch) {
                p1++;
            }

            p1 = Math.max(p1, p0 + 1);

            if (p0 < n && s.charAt(p0) == ch) {
                p0++;
            }

            if (p1 == n) return true;
        }

        return false;
    }
}
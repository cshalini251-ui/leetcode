class Solution {
    public boolean isMatch(String s, String p) {
        int i = 0, j = 0;
        int star = -1, starMatch = 0;
        int n = s.length(), m = p.length();

        while (i < n) {
            // Match ? or same char
            if (j < m && (p.charAt(j) == '?' || p.charAt(j) == s.charAt(i))) {
                i++;
                j++;
            }
            // Star found
            else if (j < m && p.charAt(j) == '*') {
                star = j;
                starMatch = i;
                j++;
            }
            // Mismatch, but we have a star before -> backtrack
            else if (star != -1) {
                j = star + 1;
                starMatch++;
                i = starMatch;
            }
            // Mismatch, no star
            else {
                return false;
            }
        }

        // Remaining * in pattern are okay
        while (j < m && p.charAt(j) == '*') {
            j++;
        }

        return j == m;
    }
}
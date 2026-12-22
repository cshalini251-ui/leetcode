class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int start, 
                           List<String> parts, 
                           List<String> result) {
        // 4 parts made
        if (parts.size() == 4) {
            if (start == s.length()) {
                result.add(String.join(".", parts));
            }
            return;
        }

        // Try 1, 2, 3 digits
        for (int len = 1; len <= 3; len++) {
            if (start + len > s.length()) break;

            String part = s.substring(start, start + len);

            // No leading zero
            if (len > 1 && part.charAt(0) == '0') break;

            // Value must be <= 255
            if (Integer.parseInt(part) > 255) break;

            parts.add(part);
            backtrack(s, start + len, parts, result);
            parts.remove(parts.size() - 1);
        }
    }
}
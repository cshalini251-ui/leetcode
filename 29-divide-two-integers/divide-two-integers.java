class Solution {
    public int divide(int dividend, int divisor) {
        // Special overflow case
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Find sign: true = negative
        boolean negative = (dividend < 0) ^ (divisor < 0);

        // Convert to long positive to avoid overflow
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        long result = 0;

        // Try from 31 down to 0
        for (int i = 31; i >= 0; i--) {
            if (a >= (b << i)) {
                a = a - (b << i);
                result = result + (1L << i);
            }
        }

        if (negative) {
            result = -result;
        }

        return (int) result;
    }
}
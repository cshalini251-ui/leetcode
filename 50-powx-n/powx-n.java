class Solution {
    public double myPow(double x, int n) {
        long N = n;
        boolean isNegative = false;

        if (N < 0) {
            isNegative = true;
            N = -N;
        }

        double ans = 1.0;
        double curr = x;

        while (N > 0) {
            if (N % 2 == 1) {
                ans = ans * curr;
            }
            curr = curr * curr;
            N = N / 2;
        }

        if (isNegative) {
            return 1.0 / ans;
        }
        return ans;
    }
}
class Solution {
    public int mySqrt(int x) {
        if (x < 2) return x;

        int left = 1, right = x, ans = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // use long to avoid overflow, mid*mid can be big
            long sq = (long) mid * mid;

            if (sq == x) {
                return mid;
            } else if (sq < x) {
                ans = mid; // possible answer, try bigger
                left = mid + 1;
            } else {
                right = mid - 1; // too big, try smaller
            }
        }
        return ans;
    }
}
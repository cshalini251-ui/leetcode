class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0; // farthest index we can reach till now

        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) {
                return false; // we are stuck, cannot even reach this i
            }
            maxReach = Math.max(maxReach, i + nums[i]);
            if (maxReach >= nums.length - 1) {
                return true; // we can already reach last index
            }
        }
        return true;
    }
}
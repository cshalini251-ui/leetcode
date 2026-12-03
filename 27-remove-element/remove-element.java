class Solution {
    public int removeElement(int[] nums, int val) {
        int i = 0; // writer - where to put good numbers

        for (int j = 0; j < nums.length; j++) { // checker
            if (nums[j] != val) {
                nums[i] = nums[j];
                i++;
            }
        }
        return i; // k = number of good elements
    }
}
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int[] nums, int index, List<Integer> curr, List<List<Integer>> res) {
        // Add whatever we have till now - every step is a subset
        res.add(new ArrayList<>(curr));

        for (int i = index; i < nums.length; i++) {
            curr.add(nums[i]); // Take
            backtrack(nums, i + 1, curr, res);
            curr.remove(curr.size() - 1); // Skip / Backtrack
        }
    }
}
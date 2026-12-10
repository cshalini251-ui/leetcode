class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        backtrack(nums, current, used, result);
        return result;
    }

    private void backtrack(int[] nums, List<Integer> current, boolean[] used, List<List<Integer>> result) {
        // Base Case: If current list is full, save it
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try every number
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue; // Already picked, skip

            // 1. PICK
            current.add(nums[i]);
            used[i] = true;

            // 2. GO DEEP
            backtrack(nums, current, used, result);

            // 3. REMOVE (Backtrack)
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}
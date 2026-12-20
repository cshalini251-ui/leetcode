class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), ans);
        return ans;
    }

    private void backtrack(int[] candidates, int remain, int start, 
                           List<Integer> curr, List<List<Integer>> ans) {
        // 1. Found one combination
        if (remain == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        // 2. Too big, stop this path
        if (remain < 0) return;

        // 3. Try every candidate from start
        for (int i = start; i < candidates.length; i++) {
            curr.add(candidates[i]); // pick
            // NOTE: we pass i, not i+1, because we can reuse same number
            backtrack(candidates, remain - candidates[i], i, curr, ans);
            curr.remove(curr.size() - 1); // backtrack / un-pick
        }
    }
}
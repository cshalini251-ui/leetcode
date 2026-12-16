/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isValidBST(TreeNode root) {
        return check(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean check(TreeNode node, long min, long max) {
        // 1. Empty tree is valid
        if (node == null) return true;

        // 2. Node must be strictly inside (min, max)
        if (node.val <= min || node.val >= max) return false;

        // 3. Left: max becomes node.val
        //    Right: min becomes node.val
        return check(node.left, min, node.val) &&
               check(node.right, node.val, max);
    }
}
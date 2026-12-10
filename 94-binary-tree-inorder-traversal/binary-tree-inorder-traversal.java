class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }

        // 1. LEFT
        inorder(node.left, result);

        // 2. ROOT
        result.add(node.val);

        // 3. RIGHT
        inorder(node.right, result);
    }
}
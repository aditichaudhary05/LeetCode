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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> preorder = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();

        if (root == null) {
            return preorder;
        }

        stack.push(root);

        while (!stack.isEmpty()) {

            TreeNode node = stack.pop();

            preorder.add(node.val);

            // Push right first
            if (node.right != null) {
                stack.push(node.right);
            }

            // Push left second
            if (node.left != null) {
                stack.push(node.left);
            }
        }

        return preorder;
    }
}
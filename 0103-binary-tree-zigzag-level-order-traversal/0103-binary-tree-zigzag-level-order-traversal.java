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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        boolean leftToRight = true;

        while (!queue.isEmpty()) {

            int size = queue.size();
            int[] row = new int[size];

            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                // Find the position to fill the node's value
                int index = leftToRight ? i : (size - 1 - i);

                row[index] = node.val;

                if (node.left != null) {
                    queue.offer(node.left);
                }

                if (node.right != null) {
                    queue.offer(node.right);
                }
            }

            // Convert array into a List
            List<Integer> level = new ArrayList<>();

            for (int val : row) {
                level.add(val);
            }

            // Reverse direction for the next level
            leftToRight = !leftToRight;

            result.add(level);
        }

        return result;
    }
}
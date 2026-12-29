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

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        int[] postIndex = {postorder.length - 1};

        return build(inorder, postorder, 0, inorder.length - 1, map, postIndex);
    }

    private TreeNode build(int[] inorder, int[] postorder,
                           int left, int right,
                           Map<Integer, Integer> map, int[] postIndex) {

        if (left > right) return null;

        // Last element is the root
        int rootVal = postorder[postIndex[0]--];

        TreeNode root = new TreeNode(rootVal);

        int index = map.get(rootVal);

        // Build right subtree first
        root.right = build(inorder, postorder, index + 1, right, map, postIndex);

        // Build left subtree
        root.left = build(inorder, postorder, left, index - 1, map, postIndex);

        return root;
    }
}
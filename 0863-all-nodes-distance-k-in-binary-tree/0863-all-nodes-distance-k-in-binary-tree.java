/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {

    private void markParents(TreeNode root, Map<TreeNode, TreeNode> parent) {

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {

            TreeNode current = queue.poll();

            if (current.left != null) {
                parent.put(current.left, current);
                queue.offer(current.left);
            }

            if (current.right != null) {
                parent.put(current.right, current);
                queue.offer(current.right);
            }
        }
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        Map<TreeNode, TreeNode> parent = new HashMap<>();
        markParents(root, parent);

        Set<TreeNode> visited = new HashSet<>();
        Queue<TreeNode> queue = new ArrayDeque<>();

        queue.offer(target);
        visited.add(target);

        int level = 0;

        while (!queue.isEmpty()) {

            if (level == k) {
                break;
            }

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                TreeNode current = queue.poll();

                // Left child
                if (current.left != null && visited.add(current.left)) {
                    queue.offer(current.left);
                }

                // Right child
                if (current.right != null && visited.add(current.right)) {
                    queue.offer(current.right);
                }

                // Parent
                TreeNode par = parent.get(current);

                if (par != null && visited.add(par)) {
                    queue.offer(par);
                }
            }

            level++;
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            result.add(queue.poll().val);
        }

        return result;
    }
}
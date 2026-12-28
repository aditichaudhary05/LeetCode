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
    public List<List<Integer>> verticalTraversal(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        List<int[]> nodes = new ArrayList<>();

        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(root, 0, 0));

        // BFS traversal
        while (!queue.isEmpty()) {

            Pair curr = queue.poll();

            TreeNode node = curr.node;
            int row = curr.row;
            int col = curr.col;

            nodes.add(new int[]{col, row, node.val});

            if (node.left != null) {
                queue.offer(new Pair(node.left, row + 1, col - 1));
            }

            if (node.right != null) {
                queue.offer(new Pair(node.right, row + 1, col + 1));
            }
        }

        // Sort by column, then row, then value
        Collections.sort(nodes, (a, b) -> {

            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }

            return Integer.compare(a[2], b[2]);
        });

        // Group nodes by column
        int prevCol = Integer.MIN_VALUE;

        for (int[] node : nodes) {

            int col = node[0];
            int val = node[2];

            if (col != prevCol) {
                result.add(new ArrayList<>());
                prevCol = col;
            }

            result.get(result.size() - 1).add(val);
        }

        return result;
    }

    class Pair {
        TreeNode node;
        int row;
        int col;

        Pair(TreeNode node, int row, int col) {
            this.node = node;
            this.row = row;
            this.col = col;
        }
    }
}
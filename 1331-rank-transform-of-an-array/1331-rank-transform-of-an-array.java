class Solution {
    public int[] arrayRankTransform(int[] arr) {

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        // Insert elements and their original indices
        for (int i = 0; i < arr.length; i++) {
            pq.offer(new int[]{arr[i], i});
        }

        int[] ans = new int[arr.length];

        int rank = 0;
        int prev = Integer.MIN_VALUE;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int value = curr[0];
            int index = curr[1];

            if (value != prev) {
                rank++;
            }

            ans[index] = rank;
            prev = value;
        }

        return ans;
    }
}
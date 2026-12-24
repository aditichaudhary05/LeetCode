class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(b[0], a[0]));
        for (int i = 0; i < score.length; i++) {
            pq.offer(new int[] { score[i], i });
        }
        String[] ans = new String[score.length];
        int rank = 1;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int index = curr[1];

            if (rank == 1) {
                ans[index] = "Gold Medal";
            } else if (rank == 2) {
                ans[index] = "Silver Medal";
            } else if (rank == 3) {
                ans[index] = "Bronze Medal";
            } else {
                ans[index] = String.valueOf(rank);
            }

            rank++;
        }
        return ans;
    }
}
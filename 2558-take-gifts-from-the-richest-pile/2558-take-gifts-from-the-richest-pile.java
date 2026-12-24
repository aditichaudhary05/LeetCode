class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : gifts) {
            pq.offer(num);
        }

        while (k > 0) {
            int max = pq.poll();
            int remaining = (int) Math.sqrt(max);
            pq.offer(remaining);
            k--;
        }

        long sum = 0;

        for (int num : pq) {
            sum += num;
        }

        return sum;
    }
}
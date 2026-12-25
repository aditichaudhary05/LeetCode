class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        Queue<int[]> queue = new LinkedList<>();

        for (int i = 0; i < tasks.length; i++) {
            freq[tasks[i] - 'A']++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0)
                maxHeap.offer(freq[i]);
        }

        int time = 0;

        while (!maxHeap.isEmpty() || !queue.isEmpty()) {

            time++;

            if (!maxHeap.isEmpty()) {
                int remaining = maxHeap.poll() - 1;

                if (remaining > 0) {
                    queue.offer(new int[] { remaining, time + n });
                }
            }

            if (!queue.isEmpty() && queue.peek()[1] == time) {
                maxHeap.offer(queue.poll()[0]);
            }
        }
        return time;
    }
}
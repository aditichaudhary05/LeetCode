class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequencies
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Min Heap
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        // Maintain heap size K
        for (int num : map.keySet()) {

            minHeap.offer(new int[]{map.get(num), num});

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Extract K most frequent elements
        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {
            ans[i] = minHeap.poll()[1];
        }

        return ans;
    }
}
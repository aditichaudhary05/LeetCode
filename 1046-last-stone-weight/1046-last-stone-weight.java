class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int x,y;

        for(int num : stones){
            pq.add(num);
        }
        if(pq.size()==0) return 0;

        while (pq.size() > 1) {
            x = pq.poll();
            y = pq.poll();

            if (x != y) {
                pq.offer(x - y);
            }
        }
        return pq.isEmpty() ? 0 : pq.poll();
    }
}
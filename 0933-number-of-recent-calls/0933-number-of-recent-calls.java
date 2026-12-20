import java.util.*;

class RecentCounter {

    Queue<Integer> q;

    public RecentCounter() {
        q = new LinkedList<>();
    }

    public int ping(int t) {

        // Add the new timestamp
        q.offer(t);

        // Remove timestamps older than 3000 milliseconds
        while (!q.isEmpty() && q.peek() < t - 3000) {
            q.poll();
        }

        // Return the number of recent calls
        return q.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
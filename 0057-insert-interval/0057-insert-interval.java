import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> ans = new ArrayList<>();

        int i = 0;
        int start = newInterval[0];
        int end = newInterval[1];

        // Phase 1: Add intervals before newInterval
        while (i < intervals.length && intervals[i][1] < start) {
            ans.add(intervals[i]);
            i++;
        }

        // Phase 2: Merge overlapping intervals
        while (i < intervals.length && intervals[i][0] <= end) {

            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);

            i++;
        }

        // Phase 3: Add merged interval
        ans.add(new int[]{start, end});

        // Add remaining intervals
        while (i < intervals.length) {
            ans.add(intervals[i]);
            i++;
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
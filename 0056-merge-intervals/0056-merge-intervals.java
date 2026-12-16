class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> ans = new ArrayList<>();

        int i = 0;

        while (i < intervals.length) {

            int start = intervals[i][0];
            int end = intervals[i][1];

            i++;

            while (i < intervals.length && intervals[i][0] <= end) {

                start = Math.min(start, intervals[i][0]);
                end = Math.max(end, intervals[i][1]);

                i++;
            }

            ans.add(new int[]{start, end});
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
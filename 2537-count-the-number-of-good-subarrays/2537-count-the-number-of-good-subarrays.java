class Solution {
    public long countGood(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int l = 0;
        long pairs = 0, count = 0;

        for (int r = 0; r < nums.length; r++) {

            int freq = map.getOrDefault(nums[r], 0);

            pairs += freq;
            map.put(nums[r], freq + 1);

            while (pairs >= k) {

                count += nums.length - r;

                int left = nums[l++];
                int leftFreq = map.get(left);

                pairs -= leftFreq - 1;

                if (leftFreq == 1) {
                    map.remove(left);
                } else {
                    map.put(left, leftFreq - 1);
                }
            }
        }

        return count;
    }
}
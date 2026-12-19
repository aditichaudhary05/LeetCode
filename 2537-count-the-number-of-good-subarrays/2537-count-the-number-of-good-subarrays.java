class Solution {
    public long countGood(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int l = 0;
        long pairs = 0;
        long count = 0;

        for (int r = 0; r < nums.length; r++) {

            pairs += map.getOrDefault(nums[r], 0);
            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            while (pairs >= k) {

                count += nums.length - r;

                map.put(nums[l], map.get(nums[l]) - 1);
                pairs -= map.get(nums[l]);

                l++;
            }
        }

        return count;
    }
}
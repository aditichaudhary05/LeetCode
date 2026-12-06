class Solution {
    public int splitArray(int[] nums, int k) {

        int max = 0;
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
            sum += nums[i];
        }

        long low = max;
        long high = sum;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            int subarrays = 1;
            long currentSum = 0;

            for (int i = 0; i < nums.length; i++) {
                if (currentSum + nums[i] <= mid) {
                    currentSum += nums[i];
                } else {
                    subarrays++;
                    currentSum = nums[i];
                }
            }

            if (subarrays > k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return (int) low;
    }
}
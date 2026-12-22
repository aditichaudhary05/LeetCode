class Solution {

    public long subArrayRanges(int[] nums) {

        return sumSubarrayMaximums(nums) - sumSubarrayMinimums(nums);
    }

    // Sum of Subarray Minimums
    public long sumSubarrayMinimums(int[] nums) {

        int n = nums.length;
        Stack<Integer> stack = new Stack<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                  (i == n || nums[stack.peek()] > nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long leftCount = mid - left;
                long rightCount = right - mid;

                sum += (long) nums[mid] * leftCount * rightCount;
            }

            stack.push(i);
        }

        return sum;
    }

    // Sum of Subarray Maximums
    public long sumSubarrayMaximums(int[] nums) {

        int n = nums.length;
        Stack<Integer> stack = new Stack<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                  (i == n || nums[stack.peek()] < nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long leftCount = mid - left;
                long rightCount = right - mid;

                sum += (long) nums[mid] * leftCount * rightCount;
            }

            stack.push(i);
        }

        return sum;
    }
}
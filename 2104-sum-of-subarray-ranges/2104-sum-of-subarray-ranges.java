class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;

        Stack<Integer> stack = new Stack<>();
        long maxSum = 0;
        long minSum = 0;

        // Calculate sum of subarray minimums
        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                  (i == n || nums[stack.peek()] > nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long leftCount = mid - left;
                long rightCount = right - mid;

                minSum += (long) nums[mid] * leftCount * rightCount;
            }

            stack.push(i);
        }

        stack.clear();

        // Calculate sum of subarray maximums
        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                  (i == n || nums[stack.peek()] < nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long leftCount = mid - left;
                long rightCount = right - mid;

                maxSum += (long) nums[mid] * leftCount * rightCount;
            }

            stack.push(i);
        }

        return maxSum - minSum;
    }
}
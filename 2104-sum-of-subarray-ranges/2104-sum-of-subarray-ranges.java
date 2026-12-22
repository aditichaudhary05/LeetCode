import java.util.*;

class Solution {

    public long subArrayRanges(int[] nums) {
        return calculate(nums, true) - calculate(nums, false);
    }

    public long calculate(int[] nums, boolean isMax) {

        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                (i == n ||
                (isMax ? nums[stack.peek()] < nums[i]
                       : nums[stack.peek()] > nums[i]))) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                sum += (long) nums[mid] * (mid - left) * (i - mid);
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return sum;
    }
}
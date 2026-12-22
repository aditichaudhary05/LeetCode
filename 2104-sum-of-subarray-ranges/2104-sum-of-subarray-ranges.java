import java.util.*;

class Solution {

    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    public long sumMin(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                  (i == n || nums[stack.peek()] > nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                sum += (long) nums[mid] * (mid - left) * (i - mid);
            }

            if (i < n) stack.push(i);
        }

        return sum;
    }

    public long sumMax(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                  (i == n || nums[stack.peek()] < nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                sum += (long) nums[mid] * (mid - left) * (i - mid);
            }

            if (i < n) stack.push(i);
        }

        return sum;
    }
}
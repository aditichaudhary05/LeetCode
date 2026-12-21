class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;

        int[] nge = new int[n];
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        Arrays.fill(nge, -1);

        for (int i = 0; i < 2 * n; i++) {

            int index = i % n;

            while (!stack.isEmpty() && nums[stack.peek()] < nums[index]) {
                nge[stack.pop()] = nums[index];
            }

            if (i < n) {
                stack.push(index);
            }
        }

        return nge;
    }
}
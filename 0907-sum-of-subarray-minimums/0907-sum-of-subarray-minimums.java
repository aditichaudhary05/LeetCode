class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int mod = 1000000007;

        int[] left = new int[n];
        int[] right = new int[n];

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        // Previous Smaller or Equal Element
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }

            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();

            stack.push(i);
        }

        stack.clear();

        // Next Strictly Smaller Element
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }

            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;

            stack.push(i);
        }

        // Calculate contribution of each element
        long sum = 0;

        for (int i = 0; i < n; i++) {
            long contribution = (long) arr[i] * left[i] * right[i];

            sum = (sum + contribution) % mod;
        }

        return (int) sum;
    }
}
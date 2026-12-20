class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("+")) {
                int top = stack.pop();
                int second = stack.peek();

                stack.push(top);
                stack.push(top + second);
            } else if (operations[i].equals("C")) {
                stack.pop();
            } else if (operations[i].equals("D")) {
                int temp = stack.peek();
                int d = 2 * temp;
                stack.push(d);
            } else {
                stack.push(Integer.parseInt(operations[i]));
            }
        }
        int finalSum = 0;
        for (int num : stack) {
            finalSum = finalSum + num;
        }

        return finalSum;
    }
}
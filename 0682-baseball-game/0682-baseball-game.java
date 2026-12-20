import java.util.*;

class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> stack = new Stack<>();
        int sum = 0;

        for (String op : operations) {

            if (op.equals("+")) {

                int top = stack.pop();
                int second = stack.peek();

                stack.push(top);

                int score = top + second;
                stack.push(score);

                sum += score;

            }
            else if (op.equals("C")) {

                sum -= stack.pop();

            }
            else if (op.equals("D")) {

                int score = 2 * stack.peek();

                stack.push(score);
                sum += score;

            }
            else {

                int score = Integer.parseInt(op);

                stack.push(score);
                sum += score;

            }
        }

        return sum;
    }
}
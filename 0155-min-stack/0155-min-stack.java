import java.util.*;

class MinStack {

    Deque<Long> stack;
    long min;

    public MinStack() {
        stack = new ArrayDeque<>();
    }

    public void push(int val) {

        if (stack.isEmpty()) {
            stack.push((long) val);
            min = val;
        }
        else if (val < min) {
            stack.push(2L * val - min);
            min = val;
        }
        else {
            stack.push((long) val);
        }
    }

    public void pop() {

        long x = stack.pop();

        if (x < min) {
            min = 2 * min - x;
        }
    }

    public int top() {

        long x = stack.peek();

        if (x < min) {
            return (int) min;
        }

        return (int) x;
    }

    public int getMin() {
        return (int) min;
    }
}
/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
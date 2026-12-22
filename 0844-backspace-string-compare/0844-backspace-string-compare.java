import java.util.*;

class Solution {
    public boolean backspaceCompare(String s, String t) {

        Stack<Character> stack1 = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '#') {
                if (!stack1.isEmpty()) {
                    stack1.pop();
                }
            }
            else {
                stack1.push(s.charAt(i));
            }
        }

        StringBuilder res1 = new StringBuilder();

        while (!stack1.isEmpty()) {
            res1.append(stack1.pop());
        }

        res1.reverse();

        Stack<Character> stack2 = new Stack<>();

        for (int i = 0; i < t.length(); i++) {

            if (t.charAt(i) == '#') {
                if (!stack2.isEmpty()) {
                    stack2.pop();
                }
            }
            else {
                stack2.push(t.charAt(i));
            }
        }

        StringBuilder res2 = new StringBuilder();

        while (!stack2.isEmpty()) {
            res2.append(stack2.pop());
        }

        res2.reverse();

        return res1.toString().equals(res2.toString());
    }
}
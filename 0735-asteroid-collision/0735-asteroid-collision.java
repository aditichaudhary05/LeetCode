class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (int asteroid : asteroids) {

            boolean alive = true;

            while (alive && asteroid < 0 && !stack.isEmpty() && stack.peek() > 0) {

                if (stack.peek() < Math.abs(asteroid)) {
                    stack.pop();
                }
                else if (stack.peek() == Math.abs(asteroid)) {
                    stack.pop();
                    alive = false;
                }
                else {
                    alive = false;
                }
            }

            if (alive) {
                stack.push(asteroid);
            }
        }

        int[] res = new int[stack.size()];

        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }

        return res;
    }
}
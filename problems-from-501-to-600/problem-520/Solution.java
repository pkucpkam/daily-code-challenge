import java.util.Arrays;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int[] stack = new int[asteroids.length];
        int top = 0;

        for (int ast : asteroids) {
            boolean alive = true;

            // Va chạm chỉ xảy ra khi phần tử đỉnh stack đi sang phải (> 0) và ast đi sang trái (< 0)
            while (alive && ast < 0 && top > 0 && stack[top - 1] > 0) {
                if (stack[top - 1] < -ast) {
                    // Thiên thạch trên stack nhỏ hơn -> bị phá hủy, ast tiếp tục xét với phần tử trước đó
                    top--;
                } else if (stack[top - 1] == -ast) {
                    // Hai thiên thạch bằng nhau -> cả hai cùng nổ
                    top--;
                    alive = false;
                } else {
                    // Thiên thạch trên stack lớn hơn -> ast bị phá hủy
                    alive = false;
                }
            }

            if (alive) {
                stack[top++] = ast;
            }
        }

        return Arrays.copyOf(stack, top);
    }
}

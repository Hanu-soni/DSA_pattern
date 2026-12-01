
import java.util.*;

public class Main {

    // All 8 possible knight moves
    static int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
    static int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

    public static int minSteps(int n, int[] source, int[] target) {

        boolean[][] visited = new boolean[n][n];

        Queue<int[]> queue = new LinkedList<>();

        // Source coordinates and steps
        queue.add(new int[]{source[0], source[1], 0});

        visited[source[0]][source[1]] = true;

        while (!queue.isEmpty()) {

            int[] curr = queue.poll();

            int x = curr[0];
            int y = curr[1];
            int steps = curr[2];

            // Target reached
            if (x == target[0] && y == target[1]) {
                return steps;
            }

            // Explore all 8 possible moves
            for (int i = 0; i < 8; i++) {

                int newX = x + dx[i];
                int newY = y + dy[i];

                // Check boundaries and visited
                if (newX >= 0 && newY >= 0 &&
                    newX < n && newY < n &&
                    !visited[newX][newY]) {

                    visited[newX][newY] = true;

                    queue.add(new int[]{
                        newX, newY, steps + 1
                    });
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int n = 8;

        int[] source = {0, 0};
        int[] target = {7, 7};

        System.out.println(minSteps(n, source, target));
    }
}

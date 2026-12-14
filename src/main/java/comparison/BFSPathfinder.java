package comparison;

import java.util.*;

public class BFSPathfinder {
    public static int[] solve(Maze maze) {
        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[maze.getRows()][maze.getCols()];

        queue.add(new int[]{maze.getStartR(), maze.getStartC(), 0}); // r, c, distance
        visited[maze.getStartR()][maze.getStartC()] = true;

        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0], c = curr[1], dist = curr[2];

            if (maze.isGoal(r, c)) return new int[]{dist, 1}; // Длина пути, 100% успех

            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (!maze.isWall(nr, nc) && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.add(new int[]{nr, nc, dist + 1});
                }
            }
        }
        return new int[]{-1, 0}; // Путь не найден
    }
}
package comparison;
import java.util.Random;

public class QLearning {
    private static final double ALPHA = 0.1;
    private static final double GAMMA = 0.9;
    private static final int MAX_EPISODES = 1000;

    public static int[] solve(Maze maze, int seed) {
        Random rand = new Random(seed + 1000);
        int rows = maze.getRows(), cols = maze.getCols();
        // Q-таблица: [row][col][action] (0:up, 1:down, 2:left, 3:right)
        double[][][] Q = new double[rows][cols][4];
        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};

        int episodes = 0;
        double epsilon = 0.2;

        // --- ЭТАП ОБУЧЕНИЯ ---
        for (int ep = 0; ep < MAX_EPISODES; ep++) {
            int r = maze.getStartR(), c = maze.getStartC();
            episodes++;

            while (!maze.isGoal(r, c)) {
                int action;
                if (rand.nextDouble() < epsilon) {
                    action = rand.nextInt(4); // Исследование
                } else {
                    action = getBestAction(Q, r, c); // Жадность
                }

                int nr = r + dirs[action][0], nc = c + dirs[action][1];
                if (maze.isWall(nr, nc)) { nr = r; nc = c; } // Отскок от стены

                double reward = maze.isGoal(nr, nc) ? 0 : -1;
                double maxNextQ = getMaxQ(Q, nr, nc);

                // Обновление Q-значения
                Q[r][c][action] += ALPHA * (reward + GAMMA * maxNextQ - Q[r][c][action]);
                r = nr; c = nc;
            }
        }

        // --- ЭТАП ТЕСТИРОВАНИЯ (Сбор метрик) ---
        int testRuns = 50;
        int successes = 0;
        int totalPathLen = 0;

        for (int t = 0; t < testRuns; t++) {
            int r = maze.getStartR(), c = maze.getStartC();
            int steps = 0;
            boolean reached = false;

            while (!maze.isGoal(r, c) && steps < 100) {
                int action = getBestAction(Q, r, c);
                int nr = r + dirs[action][0], nc = c + dirs[action][1];
                if (maze.isWall(nr, nc)) break; // Застрял
                r = nr; c = nc;
                steps++;
            }
            if (maze.isGoal(r, c)) {
                successes++;
                totalPathLen += steps;
            }
        }

        int avgPath = successes > 0 ? totalPathLen / successes : -1;
        int successRate = (successes * 100) / testRuns;

        return new int[]{avgPath, episodes, successRate};
    }

    private static int getBestAction(double[][][] Q, int r, int c) {
        int best = 0;
        for (int a = 1; a < 4; a++) {
            if (Q[r][c][a] > Q[r][c][best]) best = a;
        }
        return best;
    }

    private static double getMaxQ(double[][][] Q, int r, int c) {
        double max = Double.NEGATIVE_INFINITY;
        for (int a = 0; a < 4; a++) max = Math.max(max, Q[r][c][a]);
        return max == Double.NEGATIVE_INFINITY ? 0 : max;
    }
}
package comparison;

public class Main {
    public static void main(String[] args) {
        int mazeSize = 10; // 10x10 лабиринт
        int[] seeds = {42, 123, 2023, 777, 999};

        System.out.println("Seed | BFS Len | BFS Steps | VI Len | VI Iters | QL Len | QL Episodes | QL Success%");
        System.out.println("-------------------------------------------------------------------------------------");

        for (int seed : seeds) {
            Maze maze = new Maze(mazeSize, mazeSize, seed);

            // 1. BFS
            int[] bfsRes = BFSPathfinder.solve(maze);

            // 2. Value Iteration
            int[] viRes = ValueIteration.solve(maze);

            // 3. Q-Learning
            int[] qlRes = QLearning.solve(maze, seed);

            System.out.printf("%-4d | %-7d | %-9d | %-6d | %-8d | %-6d | %-11d | %d%%\n",
                    seed, bfsRes[0], 1, viRes[0], viRes[1], qlRes[0], qlRes[1], qlRes[2]);
        }
    }
}
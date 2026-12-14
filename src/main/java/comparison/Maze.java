package comparison;
import java.util.Random;

public class Maze {
    public static final int EMPTY = 0, WALL = 1, START = 2, GOAL = 3;
    private int[][] grid;
    private int rows, cols;
    private int startR, startC, goalR, goalC;
    private Random rand;

    public Maze(int rows, int cols, int seed) {
        this.rows = rows;
        this.cols = cols;
        this.rand = new Random(seed);
        this.grid = new int[rows][cols];
        generateMaze();
    }

    private void generateMaze() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = rand.nextDouble() < 0.2 ? WALL : EMPTY;
            }
        }
        startR = 0; startC = 0;
        goalR = rows - 1; goalC = cols - 1;
        grid[startR][startC] = START;
        grid[goalR][goalC] = GOAL;
    }

    public boolean isWall(int r, int c) {
        return r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] == WALL;
    }

    public boolean isGoal(int r, int c) {
        return r == goalR && c == goalC;
    }

    // Геттеры для координат
    public int getStartR() { return startR; }
    public int getStartC() { return startC; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
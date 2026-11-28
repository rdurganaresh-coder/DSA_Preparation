package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * // This is the robot's control interface.
 * // You should not implement it, or speculate about its implementation
 * interface Robot {
 *     // Returns true if the cell in front is open and robot moves into the cell.
 *     // Returns false if the cell in front is blocked and robot stays in the current cell.
 *     public boolean move();
 *
 *     // Robot will stay in the same cell after calling turnLeft/turnRight.
 *     // Each turn will be 90 degrees.
 *     public void turnLeft();
 *     public void turnRight();
 *
 *     // Clean the current cell.
 *     public void clean();
 * }
 */

interface Robot {
    public boolean move();
    public void turnLeft();
    public void turnRight();
    public void clean();
}

// 2. Concrete simulator implementation for local testing
class RobotImpl implements Robot {
    private final int[][] room;
    private int row;
    private int col;
    private int dir; // 0: Up, 1: Right, 2: Down, 3: Left
    private final int[] dirs = {-1, 0, 1, 0, -1};
    private final Set<List<Integer>> cleaned = new HashSet<>();

    public RobotImpl(int[][] room, int startRow, int startCol) {
        this.room = room;
        this.row = startRow;
        this.col = startCol;
        this.dir = 0; // Starts facing Up
    }

    @Override
    public boolean move() {
        int nextRow = row + dirs[dir];
        int nextCol = col + dirs[dir + 1];

        if (nextRow < 0 || nextRow >= room.length ||
                nextCol < 0 || nextCol >= room[0].length ||
                room[nextRow][nextCol] == 0) {
            return false;
        }

        row = nextRow;
        col = nextCol;
        return true;
    }

    @Override
    public void turnLeft() {
        dir = (dir + 3) % 4;
    }

    @Override
    public void turnRight() {
        dir = (dir + 1) % 4;
    }

    @Override
    public void clean() {
        cleaned.add(List.of(row, col));
    }

    public int getCleanedCount() {
        return cleaned.size();
    }
}


class Solution0489_Robot_Room_Cleaner {
    private int[] dirs = {-1, 0, 1, 0, -1};
    private Set<List<Integer>> vis = new HashSet<>();
    private Robot robot;

    public void cleanRoom(Robot robot) {
        this.robot = robot;
        dfs(0, 0, 0);
    }

    private void dfs(int i, int j, int d) {
        robot.clean();
        vis.add(List.of(i, j));
        for (int k = 0; k < 4; ++k) {
            int nd = (d + k) % 4;
            int x = i + dirs[nd], y = j + dirs[nd + 1];
            if (!vis.contains(List.of(x, y)) && robot.move()) {
                dfs(x, y, nd);
                robot.turnRight();
                robot.turnRight();
                robot.move();
                robot.turnRight();
                robot.turnRight();
            }
            robot.turnRight();
        }
    }

    // ===== Generated test cases (fallback runner: unsupported types (void cleanRoom(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0489_Robot_Room_Cleaner (unsupported types (void cleanRoom(...)))");
        try {
            Solution0489_Robot_Room_Cleaner _tcSol = new Solution0489_Robot_Room_Cleaner();
            _tcSol.cleanRoom(null);
            System.out.println("  Output  : (void completed)");
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
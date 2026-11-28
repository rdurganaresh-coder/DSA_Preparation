package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0794_Valid_Tic_Tac_Toe_State {
    private String[] board;

    public boolean validTicTacToe(String[] board) {
        this.board = board;
        int x = count('X'), o = count('O');
        if (x != o && x - 1 != o) {
            return false;
        }
        if (win('X') && x - 1 != o) {
            return false;
        }
        return !(win('O') && x != o);
    }

    private boolean win(char x) {
        for (int i = 0; i < 3; ++i) {
            if (board[i].charAt(0) == x && board[i].charAt(1) == x && board[i].charAt(2) == x) {
                return true;
            }
            if (board[0].charAt(i) == x && board[1].charAt(i) == x && board[2].charAt(i) == x) {
                return true;
            }
        }
        if (board[0].charAt(0) == x && board[1].charAt(1) == x && board[2].charAt(2) == x) {
            return true;
        }
        return board[0].charAt(2) == x && board[1].charAt(1) == x && board[2].charAt(0) == x;
    }

    private int count(char x) {
        int cnt = 0;
        for (var row : board) {
            for (var c : row.toCharArray()) {
                if (c == x) {
                    ++cnt;
                }
            }
        }
        return cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0794_Valid_Tic_Tac_Toe_State _tcSol = new Solution0794_Valid_Tic_Tac_Toe_State();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "board = [\"O \",\" \",\" \"]");
        try {
            String[] board = new String[]{"O ", " ", " "};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validTicTacToe(board)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "board = [\"XOX\",\" X \",\" \"]");
        try {
            String[] board = new String[]{"XOX", " X ", " "};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validTicTacToe(board)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "board = [\"XOX\",\"O O\",\"XOX\"]");
        try {
            String[] board = new String[]{"XOX", "O O", "XOX"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validTicTacToe(board)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}
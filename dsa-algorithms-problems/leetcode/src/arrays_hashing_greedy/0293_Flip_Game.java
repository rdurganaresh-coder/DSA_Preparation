package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.List;

class Solution0293_Flip_Game {
    public List<String> generatePossibleNextMoves(String currentState) {
        List<String> ans = new ArrayList<>();
        char[] s = currentState.toCharArray();
        for (int i = 0; i < s.length - 1; ++i) {
            if (s[i] == '+' && s[i + 1] == '+') {
                s[i] = '-';
                s[i + 1] = '-';
                ans.add(new String(s));
                s[i] = '+';
                s[i + 1] = '+';
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0293_Flip_Game _tcSol = new Solution0293_Flip_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "currentState = \"++++\"");
        try {
            String currentState = "++++";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.generatePossibleNextMoves(currentState)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"--++\",\"+--+\",\"++--\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "currentState = \"+\"");
        try {
            String currentState = "+";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.generatePossibleNextMoves(currentState)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}
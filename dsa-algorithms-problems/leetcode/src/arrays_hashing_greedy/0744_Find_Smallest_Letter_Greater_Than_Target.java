package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0744_Find_Smallest_Letter_Greater_Than_Target {
    public char nextGreatestLetter(char[] letters, char target) {
        int i = Arrays.binarySearch(letters, (char) (target + 1));
        i = i < 0 ? -i - 1 : i;
        return letters[i % letters.length];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0744_Find_Smallest_Letter_Greater_Than_Target _tcSol = new Solution0744_Find_Smallest_Letter_Greater_Than_Target();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "letters = [\"c\",\"f\",\"j\"], target = \"a\"");
        try {
            char[] letters = new char[]{'c', 'f', 'j'};
            char target = 'a';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nextGreatestLetter(letters, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"c\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "letters = [\"c\",\"f\",\"j\"], target = \"c\"");
        try {
            char[] letters = new char[]{'c', 'f', 'j'};
            char target = 'c';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nextGreatestLetter(letters, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"f\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "letters = [\"x\",\"x\",\"y\",\"y\"], target = \"z\"");
        try {
            char[] letters = new char[]{'x', 'x', 'y', 'y'};
            char target = 'z';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.nextGreatestLetter(letters, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"x\"");
        System.out.println();
    }
}
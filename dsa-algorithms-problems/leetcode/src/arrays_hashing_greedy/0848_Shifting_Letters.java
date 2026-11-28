package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0848_Shifting_Letters {
    public String shiftingLetters(String s, int[] shifts) {
        char[] cs = s.toCharArray();
        int n = cs.length;
        long t = 0;
        for (int i = n - 1; i >= 0; --i) {
            t += shifts[i];
            int j = (int) ((cs[i] - 'a' + t) % 26);
            cs[i] = (char) ('a' + j);
        }
        return String.valueOf(cs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0848_Shifting_Letters _tcSol = new Solution0848_Shifting_Letters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abc\", shifts = [3,5,9]");
        try {
            String s = "abc";
            int[] shifts = new int[]{3, 5, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shiftingLetters(s, shifts)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"rpl\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aaa\", shifts = [1,2,3]");
        try {
            String s = "aaa";
            int[] shifts = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shiftingLetters(s, shifts)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"gfd\"");
        System.out.println();
    }
}
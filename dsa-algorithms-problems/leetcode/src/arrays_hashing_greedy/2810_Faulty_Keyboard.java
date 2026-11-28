package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2810_Faulty_Keyboard {
    public String finalString(String s) {
        StringBuilder t = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == 'i') {
                t.reverse();
            } else {
                t.append(c);
            }
        }
        return t.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2810_Faulty_Keyboard _tcSol = new Solution2810_Faulty_Keyboard();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"string\"");
        try {
            String s = "string";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.finalString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"rtsng\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"poiinter\"");
        try {
            String s = "poiinter";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.finalString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"ponter\"");
        System.out.println();
    }
}
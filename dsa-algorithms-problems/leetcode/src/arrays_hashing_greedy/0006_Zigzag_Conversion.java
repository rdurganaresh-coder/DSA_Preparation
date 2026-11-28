package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.Arrays;

class Solution0006_Zigzag_Conversion {
    public String convert(String s, int numRows) {
        if (numRows == 1) {
            return s;
        }
        StringBuilder[] g = new StringBuilder[numRows];
        Arrays.setAll(g, k -> new StringBuilder());
        int i = 0, k = -1;
        for (char c : s.toCharArray()) {
            g[i].append(c);
            if (i == 0 || i == numRows - 1) {
                k = -k;
            }
            i += k;
        }
        return String.join("", g);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0006_Zigzag_Conversion _tcSol = new Solution0006_Zigzag_Conversion();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"PAYPALISHIRING\", numRows = 3");
        try {
            String s = "PAYPALISHIRING";
            int numRows = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convert(s, numRows)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"PAHNAPLSIIGYIR\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"PAYPALISHIRING\", numRows = 4");
        try {
            String s = "PAYPALISHIRING";
            int numRows = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convert(s, numRows)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"PINALSIGYAHRPI\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"A\", numRows = 1");
        try {
            String s = "A";
            int numRows = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convert(s, numRows)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"A\"");
        System.out.println();
    }
}
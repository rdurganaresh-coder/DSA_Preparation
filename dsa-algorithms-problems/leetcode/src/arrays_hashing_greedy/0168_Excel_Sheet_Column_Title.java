package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0168_Excel_Sheet_Column_Title {
    public String convertToTitle(int columnNumber) {
        StringBuilder res = new StringBuilder();
        while (columnNumber != 0) {
            --columnNumber;
            res.append((char) ('A' + columnNumber % 26));
            columnNumber /= 26;
        }
        return res.reverse().toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0168_Excel_Sheet_Column_Title _tcSol = new Solution0168_Excel_Sheet_Column_Title();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "columnNumber = 1");
        try {
            int columnNumber = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertToTitle(columnNumber)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"A\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "columnNumber = 28");
        try {
            int columnNumber = 28;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertToTitle(columnNumber)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"AB\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "columnNumber = 701");
        try {
            int columnNumber = 701;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertToTitle(columnNumber)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"ZY\"");
        System.out.println();
    }
}
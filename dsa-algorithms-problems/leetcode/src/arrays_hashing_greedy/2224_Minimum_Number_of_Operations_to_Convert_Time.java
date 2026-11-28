package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2224_Minimum_Number_of_Operations_to_Convert_Time {
    public int convertTime(String current, String correct) {
        int a = Integer.parseInt(current.substring(0, 2)) * 60
            + Integer.parseInt(current.substring(3));
        int b = Integer.parseInt(correct.substring(0, 2)) * 60
            + Integer.parseInt(correct.substring(3));
        int ans = 0, d = b - a;
        for (int i : Arrays.asList(60, 15, 5, 1)) {
            ans += d / i;
            d %= i;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2224_Minimum_Number_of_Operations_to_Convert_Time _tcSol = new Solution2224_Minimum_Number_of_Operations_to_Convert_Time();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "current = \"02:30\", correct = \"04:35\"");
        try {
            String current = "02:30";
            String correct = "04:35";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertTime(current, correct)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "current = \"11:00\", correct = \"11:01\"");
        try {
            String current = "11:00";
            String correct = "11:01";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertTime(current, correct)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
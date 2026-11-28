package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2125_Number_of_Laser_Beams_in_a_Bank {
    public int numberOfBeams(String[] bank) {
        int ans = 0, pre = 0;
        for (String row : bank) {
            int cur = 0;
            for (int i = 0; i < row.length(); ++i) {
                cur += row.charAt(i) - '0';
            }
            if (cur > 0) {
                ans += pre * cur;
                pre = cur;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2125_Number_of_Laser_Beams_in_a_Bank _tcSol = new Solution2125_Number_of_Laser_Beams_in_a_Bank();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "bank = [\"011001\",\"000000\",\"010100\",\"001000\"]");
        try {
            String[] bank = new String[]{"011001", "000000", "010100", "001000"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfBeams(bank)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "bank = [\"000\",\"111\",\"000\"]");
        try {
            String[] bank = new String[]{"000", "111", "000"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfBeams(bank)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
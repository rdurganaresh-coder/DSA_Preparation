package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1904_The_Number_of_Full_Rounds_You_Have_Played {
    public int numberOfRounds(String loginTime, String logoutTime) {
        int a = f(loginTime), b = f(logoutTime);
        if (a > b) {
            b += 1440;
        }
        return Math.max(0, b / 15 - (a + 14) / 15);
    }

    private int f(String s) {
        int h = Integer.parseInt(s.substring(0, 2));
        int m = Integer.parseInt(s.substring(3, 5));
        return h * 60 + m;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1904_The_Number_of_Full_Rounds_You_Have_Played _tcSol = new Solution1904_The_Number_of_Full_Rounds_You_Have_Played();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "loginTime = \"09:31\", logoutTime = \"10:14\"");
        try {
            String loginTime = "09:31";
            String logoutTime = "10:14";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfRounds(loginTime, logoutTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "loginTime = \"21:30\", logoutTime = \"03:00\"");
        try {
            String loginTime = "21:30";
            String logoutTime = "03:00";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfRounds(loginTime, logoutTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "22");
        System.out.println();
    }
}
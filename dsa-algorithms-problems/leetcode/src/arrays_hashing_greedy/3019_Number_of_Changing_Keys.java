package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3019_Number_of_Changing_Keys {
    public int countKeyChanges(String s) {
        int ans = 0;
        for (int i = 1; i < s.length(); ++i) {
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(i - 1))) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3019_Number_of_Changing_Keys _tcSol = new Solution3019_Number_of_Changing_Keys();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aAbBcC\"");
        try {
            String s = "aAbBcC";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countKeyChanges(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"AaAaAaaA\"");
        try {
            String s = "AaAaAaaA";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countKeyChanges(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
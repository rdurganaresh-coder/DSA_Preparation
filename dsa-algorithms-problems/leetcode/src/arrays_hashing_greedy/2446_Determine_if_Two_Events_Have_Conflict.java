package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2446_Determine_if_Two_Events_Have_Conflict {
    public boolean haveConflict(String[] event1, String[] event2) {
        return !(event1[0].compareTo(event2[1]) > 0 || event1[1].compareTo(event2[0]) < 0);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2446_Determine_if_Two_Events_Have_Conflict _tcSol = new Solution2446_Determine_if_Two_Events_Have_Conflict();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "event1 = [\"01:15\",\"02:00\"], event2 = [\"02:00\",\"03:00\"]");
        try {
            String[] event1 = new String[]{"01:15", "02:00"};
            String[] event2 = new String[]{"02:00", "03:00"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.haveConflict(event1, event2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "event1 = [\"01:00\",\"02:00\"], event2 = [\"01:20\",\"03:00\"]");
        try {
            String[] event1 = new String[]{"01:00", "02:00"};
            String[] event2 = new String[]{"01:20", "03:00"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.haveConflict(event1, event2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "event1 = [\"10:00\",\"11:00\"], event2 = [\"14:00\",\"15:00\"]");
        try {
            String[] event1 = new String[]{"10:00", "11:00"};
            String[] event2 = new String[]{"14:00", "15:00"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.haveConflict(event1, event2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
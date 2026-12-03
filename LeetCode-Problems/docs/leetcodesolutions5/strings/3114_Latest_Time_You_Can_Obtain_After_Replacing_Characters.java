import util.*;

class Solution3114_Latest_Time_You_Can_Obtain_After_Replacing_Characters {
    public String findLatestTime(String s) {
        for (int h = 11;; h--) {
            for (int m = 59; m >= 0; m--) {
                String t = String.format("%02d:%02d", h, m);
                boolean ok = true;
                for (int i = 0; i < s.length(); i++) {
                    if (s.charAt(i) != '?' && s.charAt(i) != t.charAt(i)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    return t;
                }
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3114_Latest_Time_You_Can_Obtain_After_Replacing_Characters _tcSol = new Solution3114_Latest_Time_You_Can_Obtain_After_Replacing_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1?:?4\"");
        try {
            String s = "1?:?4";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLatestTime(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"11:54\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"0?:5?\"");
        try {
            String s = "0?:5?";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLatestTime(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"09:59\"");
        System.out.println();
    }
}
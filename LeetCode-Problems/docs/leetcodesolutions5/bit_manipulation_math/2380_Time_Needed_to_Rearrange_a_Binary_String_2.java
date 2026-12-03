import util.*;

class Solution2380_Time_Needed_to_Rearrange_a_Binary_String_2 {
    public int secondsToRemoveOccurrences(String s) {
        int ans = 0, cnt = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') {
                ++cnt;
            } else if (cnt > 0) {
                ans = Math.max(ans + 1, cnt);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2380_Time_Needed_to_Rearrange_a_Binary_String_2 _tcSol = new Solution2380_Time_Needed_to_Rearrange_a_Binary_String_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"0110101\"");
        try {
            String s = "0110101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.secondsToRemoveOccurrences(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"11100\"");
        try {
            String s = "11100";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.secondsToRemoveOccurrences(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
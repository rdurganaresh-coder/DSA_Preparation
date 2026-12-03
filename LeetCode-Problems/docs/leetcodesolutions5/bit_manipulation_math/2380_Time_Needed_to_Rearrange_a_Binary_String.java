import util.*;

class Solution2380_Time_Needed_to_Rearrange_a_Binary_String {
    public int secondsToRemoveOccurrences(String s) {
        char[] cs = s.toCharArray();
        boolean find = true;
        int ans = 0;
        while (find) {
            find = false;
            for (int i = 0; i < cs.length - 1; ++i) {
                if (cs[i] == '0' && cs[i + 1] == '1') {
                    char t = cs[i];
                    cs[i] = cs[i + 1];
                    cs[i + 1] = t;
                    ++i;
                    find = true;
                }
            }
            if (find) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2380_Time_Needed_to_Rearrange_a_Binary_String _tcSol = new Solution2380_Time_Needed_to_Rearrange_a_Binary_String();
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
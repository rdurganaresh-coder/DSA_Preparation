import util.*;

class Solution1647_Minimum_Deletions_to_Make_Character_Frequencies_Unique {
    public int minDeletions(String s) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        Arrays.sort(cnt);
        int ans = 0, pre = 1 << 30;
        for (int i = 25; i >= 0; --i) {
            int v = cnt[i];
            if (pre == 0) {
                ans += v;
            } else if (v >= pre) {
                ans += v - pre + 1;
                --pre;
            } else {
                pre = v;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1647_Minimum_Deletions_to_Make_Character_Frequencies_Unique _tcSol = new Solution1647_Minimum_Deletions_to_Make_Character_Frequencies_Unique();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aab\"");
        try {
            String s = "aab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aaabbbcc\"");
        try {
            String s = "aaabbbcc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"ceabaacb\"");
        try {
            String s = "ceabaacb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}
import util.*;

class Solution1156_Swap_For_Longest_Repeated_Character_Substring {
    public int maxRepOpt1(String text) {
        int[] cnt = new int[26];
        int n = text.length();
        for (int i = 0; i < n; ++i) {
            ++cnt[text.charAt(i) - 'a'];
        }
        int ans = 0, i = 0;
        while (i < n) {
            int j = i;
            while (j < n && text.charAt(j) == text.charAt(i)) {
                ++j;
            }
            int l = j - i;
            int k = j + 1;
            while (k < n && text.charAt(k) == text.charAt(i)) {
                ++k;
            }
            int r = k - j - 1;
            ans = Math.max(ans, Math.min(l + r + 1, cnt[text.charAt(i) - 'a']));
            i = j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1156_Swap_For_Longest_Repeated_Character_Substring _tcSol = new Solution1156_Swap_For_Longest_Repeated_Character_Substring();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "text = \"ababa\"");
        try {
            String text = "ababa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxRepOpt1(text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "text = \"aaabaaa\"");
        try {
            String text = "aaabaaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxRepOpt1(text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "text = \"aaaaa\"");
        try {
            String text = "aaaaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxRepOpt1(text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}
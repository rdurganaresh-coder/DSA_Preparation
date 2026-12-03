import util.*;

class Solution2982_Find_Longest_Special_Substring_That_Occurs_Thrice_II {
    private String s;
    private int n;

    public int maximumLength(String s) {
        this.s = s;
        n = s.length();
        int l = 0, r = n;
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l == 0 ? -1 : l;
    }

    private boolean check(int x) {
        int[] cnt = new int[26];
        for (int i = 0; i < n;) {
            int j = i + 1;
            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            int k = s.charAt(i) - 'a';
            cnt[k] += Math.max(0, j - i - x + 1);
            if (cnt[k] >= 3) {
                return true;
            }
            i = j;
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2982_Find_Longest_Special_Substring_That_Occurs_Thrice_II _tcSol = new Solution2982_Find_Longest_Special_Substring_That_Occurs_Thrice_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aaaa\"");
        try {
            String s = "aaaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcdef\"");
        try {
            String s = "abcdef";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"abcaba\"");
        try {
            String s = "abcaba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumLength(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
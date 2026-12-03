import util.*;

class Solution3399_Smallest_Substring_With_Identical_Characters_II {
    private char[] s;
    private int numOps;

    public int minLength(String s, int numOps) {
        this.numOps = numOps;
        this.s = s.toCharArray();
        int l = 1, r = s.length();
        while (l < r) {
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private boolean check(int m) {
        int cnt = 0;
        if (m == 1) {
            char[] t = {'0', '1'};
            for (int i = 0; i < s.length; ++i) {
                if (s[i] == t[i & 1]) {
                    ++cnt;
                }
            }
            cnt = Math.min(cnt, s.length - cnt);
        } else {
            int k = 0;
            for (int i = 0; i < s.length; ++i) {
                ++k;
                if (i == s.length - 1 || s[i] != s[i + 1]) {
                    cnt += k / (m + 1);
                    k = 0;
                }
            }
        }
        return cnt <= numOps;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3399_Smallest_Substring_With_Identical_Characters_II _tcSol = new Solution3399_Smallest_Substring_With_Identical_Characters_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"000001\", numOps = 1");
        try {
            String s = "000001";
            int numOps = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLength(s, numOps)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"0000\", numOps = 2");
        try {
            String s = "0000";
            int numOps = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLength(s, numOps)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"0101\", numOps = 0");
        try {
            String s = "0101";
            int numOps = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLength(s, numOps)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}

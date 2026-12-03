import util.*;

class Solution0821_Shortest_Distance_to_a_Character {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] ans = new int[n];
        final int inf = 1 << 30;
        Arrays.fill(ans, inf);
        for (int i = 0, pre = -inf; i < n; ++i) {
            if (s.charAt(i) == c) {
                pre = i;
            }
            ans[i] = Math.min(ans[i], i - pre);
        }
        for (int i = n - 1, suf = inf; i >= 0; --i) {
            if (s.charAt(i) == c) {
                suf = i;
            }
            ans[i] = Math.min(ans[i], suf - i);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0821_Shortest_Distance_to_a_Character _tcSol = new Solution0821_Shortest_Distance_to_a_Character();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"loveleetcode\", c = \"e\"");
        try {
            String s = "loveleetcode";
            char c = 'e';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shortestToChar(s, c)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,1,0,1,0,0,1,2,2,1,0]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aaab\", c = \"b\"");
        try {
            String s = "aaab";
            char c = 'b';
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shortestToChar(s, c)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,1,0]");
        System.out.println();
    }
}
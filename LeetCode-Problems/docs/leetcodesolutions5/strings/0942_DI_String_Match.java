import util.*;

class Solution0942_DI_String_Match {
    public int[] diStringMatch(String s) {
        int n = s.length();
        int low = 0, high = n;
        int[] ans = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'I') {
                ans[i] = low++;
            } else {
                ans[i] = high--;
            }
        }
        ans[n] = low;
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0942_DI_String_Match _tcSol = new Solution0942_DI_String_Match();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"IDID\"");
        try {
            String s = "IDID";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.diStringMatch(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,4,1,3,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"III\"");
        try {
            String s = "III";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.diStringMatch(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,2,3]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"DDI\"");
        try {
            String s = "DDI";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.diStringMatch(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,0,1]");
        System.out.println();
    }
}
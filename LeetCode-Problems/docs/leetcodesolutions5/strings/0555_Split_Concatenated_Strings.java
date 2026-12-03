import util.*;

class Solution0555_Split_Concatenated_Strings {
    public String splitLoopedString(String[] strs) {
        int n = strs.length;
        for (int i = 0; i < n; ++i) {
            String s = strs[i];
            String t = new StringBuilder(s).reverse().toString();
            if (s.compareTo(t) < 0) {
                strs[i] = t;
            }
        }
        String ans = "";
        for (int i = 0; i < n; ++i) {
            String s = strs[i];
            StringBuilder sb = new StringBuilder();
            for (int j = i + 1; j < n; ++j) {
                sb.append(strs[j]);
            }
            for (int j = 0; j < i; ++j) {
                sb.append(strs[j]);
            }
            String t = sb.toString();
            for (int j = 0; j < s.length(); ++j) {
                String a = s.substring(j);
                String b = s.substring(0, j);
                String cur = a + t + b;
                if (ans.compareTo(cur) < 0) {
                    ans = cur;
                }
                cur = new StringBuilder(b)
                          .reverse()
                          .append(t)
                          .append(new StringBuilder(a).reverse().toString())
                          .toString();
                if (ans.compareTo(cur) < 0) {
                    ans = cur;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0555_Split_Concatenated_Strings _tcSol = new Solution0555_Split_Concatenated_Strings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "strs = [\"abc\",\"xyz\"]");
        try {
            String[] strs = new String[]{"abc", "xyz"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitLoopedString(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"zyxcba\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "strs = [\"abc\"]");
        try {
            String[] strs = new String[]{"abc"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitLoopedString(strs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"cba\"");
        System.out.println();
    }
}
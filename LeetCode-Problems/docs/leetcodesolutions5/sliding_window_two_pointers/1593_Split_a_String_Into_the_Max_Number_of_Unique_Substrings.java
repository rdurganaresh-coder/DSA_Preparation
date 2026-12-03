import util.*;

class Solution1593_Split_a_String_Into_the_Max_Number_of_Unique_Substrings {
    private Set<String> st = new HashSet<>();
    private int ans;
    private String s;

    public int maxUniqueSplit(String s) {
        this.s = s;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (st.size() + s.length() - i <= ans) {
            return;
        }
        if (i >= s.length()) {
            ans = Math.max(ans, st.size());
            return;
        }
        for (int j = i + 1; j <= s.length(); ++j) {
            String t = s.substring(i, j);
            if (st.add(t)) {
                dfs(j);
                st.remove(t);
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1593_Split_a_String_Into_the_Max_Number_of_Unique_Substrings _tcSol = new Solution1593_Split_a_String_Into_the_Max_Number_of_Unique_Substrings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"ababccc\"");
        try {
            String s = "ababccc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxUniqueSplit(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aba\"");
        try {
            String s = "aba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxUniqueSplit(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"aa\"");
        try {
            String s = "aa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxUniqueSplit(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}

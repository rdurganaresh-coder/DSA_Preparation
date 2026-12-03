import util.*;

class Solution1794_Count_Pairs_of_Equal_Substrings_With_Minimum_Difference {
    public int countQuadruples(String firstString, String secondString) {
        int[] last = new int[26];
        for (int i = 0; i < secondString.length(); ++i) {
            last[secondString.charAt(i) - 'a'] = i + 1;
        }
        int ans = 0, mi = 1 << 30;
        for (int i = 0; i < firstString.length(); ++i) {
            int j = last[firstString.charAt(i) - 'a'];
            if (j > 0) {
                int t = i - j;
                if (mi > t) {
                    mi = t;
                    ans = 1;
                } else if (mi == t) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1794_Count_Pairs_of_Equal_Substrings_With_Minimum_Difference _tcSol = new Solution1794_Count_Pairs_of_Equal_Substrings_With_Minimum_Difference();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "firstString = \"abcd\", secondString = \"bccda\"");
        try {
            String firstString = "abcd";
            String secondString = "bccda";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countQuadruples(firstString, secondString)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "firstString = \"ab\", secondString = \"cd\"");
        try {
            String firstString = "ab";
            String secondString = "cd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countQuadruples(firstString, secondString)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
import util.*;

class Solution2390_Removing_Stars_From_a_String {
    public String removeStars(String s) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == '*') {
                ans.deleteCharAt(ans.length() - 1);
            } else {
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2390_Removing_Stars_From_a_String _tcSol = new Solution2390_Removing_Stars_From_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"leetcod*e\"");
        try {
            String s = "leetcod*e";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeStars(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"lecoe\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"erase*\"");
        try {
            String s = "erase*";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeStars(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"\"");
        System.out.println();
    }
}
import util.*;

class Solution1974_Minimum_Time_to_Type_Word_Using_Special_Typewriter {
    public int minTimeToType(String word) {
        int ans = word.length();
        char a = 'a';
        for (char c : word.toCharArray()) {
            int d = Math.abs(a - c);
            ans += Math.min(d, 26 - d);
            a = c;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1974_Minimum_Time_to_Type_Word_Using_Special_Typewriter _tcSol = new Solution1974_Minimum_Time_to_Type_Word_Using_Special_Typewriter();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"abc\"");
        try {
            String word = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minTimeToType(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"bza\"");
        try {
            String word = "bza";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minTimeToType(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word = \"zjpc\"");
        try {
            String word = "zjpc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minTimeToType(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "34");
        System.out.println();
    }
}

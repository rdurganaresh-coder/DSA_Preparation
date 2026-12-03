import util.*;

class Solution3403_Find_the_Lexicographically_Largest_String_From_the_Box_I {
    public String answerString(String word, int numFriends) {
        if (numFriends == 1) {
            return word;
        }
        int n = word.length();
        String ans = "";
        for (int i = 0; i < n; ++i) {
            String t = word.substring(i, Math.min(n, i + n - (numFriends - 1)));
            if (ans.compareTo(t) < 0) {
                ans = t;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3403_Find_the_Lexicographically_Largest_String_From_the_Box_I _tcSol = new Solution3403_Find_the_Lexicographically_Largest_String_From_the_Box_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"dbca\", numFriends = 2");
        try {
            String word = "dbca";
            int numFriends = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.answerString(word, numFriends)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"dbc\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"gggg\", numFriends = 4");
        try {
            String word = "gggg";
            int numFriends = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.answerString(word, numFriends)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"g\"");
        System.out.println();
    }
}
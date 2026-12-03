import util.*;

class Solution1832_Check_if_the_Sentence_Is_Pangram {
    public boolean checkIfPangram(String sentence) {
        boolean[] vis = new boolean[26];
        for (int i = 0; i < sentence.length(); ++i) {
            vis[sentence.charAt(i) - 'a'] = true;
        }
        for (boolean v : vis) {
            if (!v) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1832_Check_if_the_Sentence_Is_Pangram _tcSol = new Solution1832_Check_if_the_Sentence_Is_Pangram();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "sentence = \"thequickbrownfoxjumpsoverthelazydog\"");
        try {
            String sentence = "thequickbrownfoxjumpsoverthelazydog";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkIfPangram(sentence)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "sentence = \"leetcode\"");
        try {
            String sentence = "leetcode";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkIfPangram(sentence)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
import util.*;

class Solution2047_Number_of_Valid_Words_in_a_Sentence {
    public int countValidWords(String sentence) {
        int ans = 0;
        for (String s : sentence.split(" ")) {
            ans += check(s.toCharArray());
        }
        return ans;
    }

    private int check(char[] s) {
        if (s.length == 0) {
            return 0;
        }
        boolean st = false;
        for (int i = 0; i < s.length; ++i) {
            if (Character.isDigit(s[i])) {
                return 0;
            }
            if ((s[i] == '!' || s[i] == '.' || s[i] == ',') && i < s.length - 1) {
                return 0;
            }
            if (s[i] == '-') {
                if (st || i == 0 || i == s.length - 1) {
                    return 0;
                }
                if (!Character.isAlphabetic(s[i - 1]) || !Character.isAlphabetic(s[i + 1])) {
                    return 0;
                }
                st = true;
            }
        }
        return 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2047_Number_of_Valid_Words_in_a_Sentence _tcSol = new Solution2047_Number_of_Valid_Words_in_a_Sentence();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "sentence = \"cat and dog\"");
        try {
            String sentence = "cat and dog";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countValidWords(sentence)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "sentence = \"!this 1-s b8d!\"");
        try {
            String sentence = "!this 1-s b8d!";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countValidWords(sentence)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "sentence = \"alice and bob are playing stone-game10\"");
        try {
            String sentence = "alice and bob are playing stone-game10";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countValidWords(sentence)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}

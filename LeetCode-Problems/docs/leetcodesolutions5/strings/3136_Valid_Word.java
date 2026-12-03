import util.*;

class Solution3136_Valid_Word {
    public boolean isValid(String word) {
        if (word.length() < 3) {
            return false;
        }
        boolean hasVowel = false, hasConsonant = false;
        boolean[] vs = new boolean[26];
        for (char c : "aeiou".toCharArray()) {
            vs[c - 'a'] = true;
        }
        for (char c : word.toCharArray()) {
            if (Character.isAlphabetic(c)) {
                if (vs[Character.toLowerCase(c) - 'a']) {
                    hasVowel = true;
                } else {
                    hasConsonant = true;
                }
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }
        return hasVowel && hasConsonant;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3136_Valid_Word _tcSol = new Solution3136_Valid_Word();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"234Adas\"");
        try {
            String word = "234Adas";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"b3\"");
        try {
            String word = "b3";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word = \"a3$e\"");
        try {
            String word = "a3$e";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
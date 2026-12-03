import util.*;

class Solution2828_Check_if_a_String_Is_an_Acronym_of_Words {
    public boolean isAcronym(List<String> words, String s) {
        StringBuilder t = new StringBuilder();
        for (var w : words) {
            t.append(w.charAt(0));
        }
        return t.toString().equals(s);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2828_Check_if_a_String_Is_an_Acronym_of_Words _tcSol = new Solution2828_Check_if_a_String_Is_an_Acronym_of_Words();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"alice\",\"bob\",\"charlie\"], s = \"abc\"");
        try {
            List<String> words = LeetCodeUtils.list("alice", "bob", "charlie");
            String s = "abc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isAcronym(words, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"an\",\"apple\"], s = \"a\"");
        try {
            List<String> words = LeetCodeUtils.list("an", "apple");
            String s = "a";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isAcronym(words, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "words = [\"never\",\"gonna\",\"give\",\"up\",\"on\",\"you\"], s = \"ngguoy\"");
        try {
            List<String> words = LeetCodeUtils.list("never", "gonna", "give", "up", "on", "you");
            String s = "ngguoy";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isAcronym(words, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}
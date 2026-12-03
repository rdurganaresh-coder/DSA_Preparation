import util.*;

class Solution0151_Reverse_Words_in_a_String_2 {
    public String reverseWords(String s) {
        List<String> words = Arrays.asList(s.trim().split("\\s+"));
        Collections.reverse(words);
        return String.join(" ", words);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0151_Reverse_Words_in_a_String_2 _tcSol = new Solution0151_Reverse_Words_in_a_String_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"the sky is blue\"");
        try {
            String s = "the sky is blue";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseWords(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"blue is sky the\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \" hello world \"");
        try {
            String s = " hello world ";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseWords(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"world hello\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"a good example\"");
        try {
            String s = "a good example";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseWords(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"example good a\"");
        System.out.println();
    }
}
import util.*;

class Solution0557_Reverse_Words_in_a_String_III {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        for (int i = 0; i < words.length; ++i) {
            words[i] = new StringBuilder(words[i]).reverse().toString();
        }
        return String.join(" ", words);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0557_Reverse_Words_in_a_String_III _tcSol = new Solution0557_Reverse_Words_in_a_String_III();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"Let's take LeetCode contest\"");
        try {
            String s = "Let's take LeetCode contest";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseWords(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"s'teL ekat edoCteeL tsetnoc\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"Mr Ding\"");
        try {
            String s = "Mr Ding";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseWords(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"rM gniD\"");
        System.out.println();
    }
}

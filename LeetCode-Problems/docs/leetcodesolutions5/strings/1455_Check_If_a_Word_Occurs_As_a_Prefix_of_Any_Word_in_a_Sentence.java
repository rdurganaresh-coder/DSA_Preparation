import util.*;

class Solution1455_Check_If_a_Word_Occurs_As_a_Prefix_of_Any_Word_in_a_Sentence {
    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; ++i) {
            if (words[i].startsWith(searchWord)) {
                return i + 1;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1455_Check_If_a_Word_Occurs_As_a_Prefix_of_Any_Word_in_a_Sentence _tcSol = new Solution1455_Check_If_a_Word_Occurs_As_a_Prefix_of_Any_Word_in_a_Sentence();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "sentence = \"i love eating burger\", searchWord = \"burg\"");
        try {
            String sentence = "i love eating burger";
            String searchWord = "burg";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPrefixOfWord(sentence, searchWord)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "sentence = \"this problem is an easy problem\", searchWord = \"pro\"");
        try {
            String sentence = "this problem is an easy problem";
            String searchWord = "pro";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPrefixOfWord(sentence, searchWord)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "sentence = \"i am tired\", searchWord = \"you\"");
        try {
            String sentence = "i am tired";
            String searchWord = "you";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPrefixOfWord(sentence, searchWord)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
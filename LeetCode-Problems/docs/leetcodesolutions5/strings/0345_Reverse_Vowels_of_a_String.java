import util.*;

class Solution0345_Reverse_Vowels_of_a_String {
    public String reverseVowels(String s) {
        boolean[] vowels = new boolean[128];
        for (char c : "aeiouAEIOU".toCharArray()) {
            vowels[c] = true;
        }
        char[] cs = s.toCharArray();
        int i = 0, j = cs.length - 1;
        while (i < j) {
            while (i < j && !vowels[cs[i]]) {
                ++i;
            }
            while (i < j && !vowels[cs[j]]) {
                --j;
            }
            if (i < j) {
                char t = cs[i];
                cs[i] = cs[j];
                cs[j] = t;
                ++i;
                --j;
            }
        }
        return String.valueOf(cs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0345_Reverse_Vowels_of_a_String _tcSol = new Solution0345_Reverse_Vowels_of_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"IceCreAm\"");
        try {
            String s = "IceCreAm";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseVowels(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"AceCreIm\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"leetcode\"");
        try {
            String s = "leetcode";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseVowels(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"leotcede\"");
        System.out.println();
    }
}
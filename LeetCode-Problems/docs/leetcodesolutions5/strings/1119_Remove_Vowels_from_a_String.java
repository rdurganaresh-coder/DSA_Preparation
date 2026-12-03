import util.*;

class Solution1119_Remove_Vowels_from_a_String {
    public String removeVowels(String s) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (!(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')) {
                ans.append(c);
            }
        }
        return ans.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1119_Remove_Vowels_from_a_String _tcSol = new Solution1119_Remove_Vowels_from_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"leetcodeisacommunityforcoders\"");
        try {
            String s = "leetcodeisacommunityforcoders";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeVowels(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"ltcdscmmntyfrcdrs\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aeiou\"");
        try {
            String s = "aeiou";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeVowels(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"\"");
        System.out.println();
    }
}
import util.*;

class Solution1309_Decrypt_String_from_Alphabet_to_Integer_Mapping {
    public String freqAlphabets(String s) {
        int i = 0, n = s.length();
        StringBuilder ans = new StringBuilder();
        while (i < n) {
            if (i + 2 < n && s.charAt(i + 2) == '#') {
                ans.append((char) ('a' + Integer.parseInt(s.substring(i, i + 2)) - 1));
                i += 3;
            } else {
                ans.append((char) ('a' + Integer.parseInt(s.substring(i, i + 1)) - 1));
                i++;
            }
        }
        return ans.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1309_Decrypt_String_from_Alphabet_to_Integer_Mapping _tcSol = new Solution1309_Decrypt_String_from_Alphabet_to_Integer_Mapping();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"10#11#12\"");
        try {
            String s = "10#11#12";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.freqAlphabets(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"jkab\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"1326#\"");
        try {
            String s = "1326#";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.freqAlphabets(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"acz\"");
        System.out.println();
    }
}

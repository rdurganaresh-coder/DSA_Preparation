import util.*;

class Solution3210_Find_the_Encrypted_String {
    public String getEncryptedString(String s, int k) {
        char[] cs = s.toCharArray();
        int n = cs.length;
        for (int i = 0; i < n; ++i) {
            cs[i] = s.charAt((i + k) % n);
        }
        return new String(cs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3210_Find_the_Encrypted_String _tcSol = new Solution3210_Find_the_Encrypted_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"dart\", k = 3");
        try {
            String s = "dart";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getEncryptedString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"tdar\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aaa\", k = 1");
        try {
            String s = "aaa";
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getEncryptedString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aaa\"");
        System.out.println();
    }
}
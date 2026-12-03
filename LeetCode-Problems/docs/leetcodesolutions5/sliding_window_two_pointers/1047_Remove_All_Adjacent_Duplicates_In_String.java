import util.*;

class Solution1047_Remove_All_Adjacent_Duplicates_In_String {
    public String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == c) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1047_Remove_All_Adjacent_Duplicates_In_String _tcSol = new Solution1047_Remove_All_Adjacent_Duplicates_In_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abbaca\"");
        try {
            String s = "abbaca";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeDuplicates(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"ca\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"azxxzy\"");
        try {
            String s = "azxxzy";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeDuplicates(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"ay\"");
        System.out.println();
    }
}
import util.*;

class Solution1897_Redistribute_Characters_to_Make_All_Strings_Equal {
    public boolean makeEqual(String[] words) {
        int[] cnt = new int[26];
        for (var w : words) {
            for (char c : w.toCharArray()) {
                ++cnt[c - 'a'];
            }
        }
        int n = words.length;
        for (int v : cnt) {
            if (v % n != 0) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1897_Redistribute_Characters_to_Make_All_Strings_Equal _tcSol = new Solution1897_Redistribute_Characters_to_Make_All_Strings_Equal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"abc\",\"aabc\",\"bc\"]");
        try {
            String[] words = new String[]{"abc", "aabc", "bc"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.makeEqual(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"ab\",\"a\"]");
        try {
            String[] words = new String[]{"ab", "a"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.makeEqual(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}

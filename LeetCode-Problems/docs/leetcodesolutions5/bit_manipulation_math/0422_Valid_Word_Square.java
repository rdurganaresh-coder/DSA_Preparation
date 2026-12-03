import util.*;

class Solution0422_Valid_Word_Square {
    public boolean validWordSquare(List<String> words) {
        int m = words.size();
        for (int i = 0; i < m; ++i) {
            int n = words.get(i).length();
            for (int j = 0; j < n; ++j) {
                if (j >= m || i >= words.get(j).length()) {
                    return false;
                }
                if (words.get(i).charAt(j) != words.get(j).charAt(i)) {
                    return false;
                }
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0422_Valid_Word_Square _tcSol = new Solution0422_Valid_Word_Square();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "words = [\"abcd\",\"bnrt\",\"crmy\",\"dtye\"]");
        try {
            List<String> words = LeetCodeUtils.list("abcd", "bnrt", "crmy", "dtye");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validWordSquare(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "words = [\"abcd\",\"bnrt\",\"crm\",\"dt\"]");
        try {
            List<String> words = LeetCodeUtils.list("abcd", "bnrt", "crm", "dt");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validWordSquare(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "words = [\"ball\",\"area\",\"read\",\"lady\"]");
        try {
            List<String> words = LeetCodeUtils.list("ball", "area", "read", "lady");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validWordSquare(words)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
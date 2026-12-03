import util.*;

class Solution1147_Longest_Chunked_Palindrome_Decomposition {
    public int longestDecomposition(String text) {
        int ans = 0;
        for (int i = 0, j = text.length() - 1; i <= j;) {
            boolean ok = false;
            for (int k = 1; i + k - 1 < j - k + 1; ++k) {
                if (check(text, i, j - k + 1, k)) {
                    ans += 2;
                    i += k;
                    j -= k;
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                ++ans;
                break;
            }
        }
        return ans;
    }

    private boolean check(String s, int i, int j, int k) {
        while (k-- > 0) {
            if (s.charAt(i++) != s.charAt(j++)) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1147_Longest_Chunked_Palindrome_Decomposition _tcSol = new Solution1147_Longest_Chunked_Palindrome_Decomposition();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "text = \"ghiabcdefhelloadamhelloabcdefghi\"");
        try {
            String text = "ghiabcdefhelloadamhelloabcdefghi";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestDecomposition(text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "text = \"merchant\"");
        try {
            String text = "merchant";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestDecomposition(text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "text = \"antaprezatepzapreanta\"");
        try {
            String text = "antaprezatepzapreanta";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestDecomposition(text)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();
    }
}
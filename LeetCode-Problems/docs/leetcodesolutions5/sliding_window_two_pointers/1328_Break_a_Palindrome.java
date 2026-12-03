import util.*;

class Solution1328_Break_a_Palindrome {
    public String breakPalindrome(String palindrome) {
        int n = palindrome.length();
        if (n == 1) {
            return "";
        }
        char[] s = palindrome.toCharArray();
        int i = 0;
        while (i < n / 2 && s[i] == 'a') {
            ++i;
        }
        if (i == n / 2) {
            s[n - 1] = 'b';
        } else {
            s[i] = 'a';
        }
        return String.valueOf(s);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1328_Break_a_Palindrome _tcSol = new Solution1328_Break_a_Palindrome();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "palindrome = \"abccba\"");
        try {
            String palindrome = "abccba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.breakPalindrome(palindrome)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aaccba\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "palindrome = \"a\"");
        try {
            String palindrome = "a";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.breakPalindrome(palindrome)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"\"");
        System.out.println();
    }
}

import util.*;

class Solution0125_Valid_Palindrome {
    public boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (!Character.isLetterOrDigit(s.charAt(i))) {
                ++i;
            } else if (!Character.isLetterOrDigit(s.charAt(j))) {
                --j;
            } else if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            } else {
                ++i;
                --j;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0125_Valid_Palindrome _tcSol = new Solution0125_Valid_Palindrome();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"A man, a plan, a canal: Panama\"");
        try {
            String s = "A man, a plan, a canal: Panama";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"race a car\"");
        try {
            String s = "race a car";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \" \"");
        try {
            String s = " ";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}
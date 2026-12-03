import util.*;

class Solution2566_Maximum_Difference_by_Remapping_a_Digit {
    public int minMaxDifference(int num) {
        String s = String.valueOf(num);
        int mi = Integer.parseInt(s.replace(s.charAt(0), '0'));
        for (char c : s.toCharArray()) {
            if (c != '9') {
                return Integer.parseInt(s.replace(c, '9')) - mi;
            }
        }
        return num - mi;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2566_Maximum_Difference_by_Remapping_a_Digit _tcSol = new Solution2566_Maximum_Difference_by_Remapping_a_Digit();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 11891");
        try {
            int num = 11891;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minMaxDifference(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "99009");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 90");
        try {
            int num = 90;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minMaxDifference(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "99");
        System.out.println();
    }
}
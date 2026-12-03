import util.*;

class Solution1432_Max_Difference_You_Can_Get_From_Changing_an_Integer {
    public int maxDiff(int num) {
        String a = String.valueOf(num);
        String b = a;
        for (int i = 0; i < a.length(); ++i) {
            if (a.charAt(i) != '9') {
                a = a.replace(a.charAt(i), '9');
                break;
            }
        }
        if (b.charAt(0) != '1') {
            b = b.replace(b.charAt(0), '1');
        } else {
            for (int i = 1; i < b.length(); ++i) {
                if (b.charAt(i) != '0' && b.charAt(i) != '1') {
                    b = b.replace(b.charAt(i), '0');
                    break;
                }
            }
        }
        return Integer.parseInt(a) - Integer.parseInt(b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1432_Max_Difference_You_Can_Get_From_Changing_an_Integer _tcSol = new Solution1432_Max_Difference_You_Can_Get_From_Changing_an_Integer();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 555");
        try {
            int num = 555;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDiff(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "888");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 9");
        try {
            int num = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDiff(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();
    }
}
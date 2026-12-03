import util.*;

class Solution0989_Add_to_Array_Form_of_Integer {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> ans = new ArrayList<>();
        for (int i = num.length - 1; i >= 0 || k > 0; --i) {
            k += (i >= 0 ? num[i] : 0);
            ans.add(k % 10);
            k /= 10;
        }
        Collections.reverse(ans);
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0989_Add_to_Array_Form_of_Integer _tcSol = new Solution0989_Add_to_Array_Form_of_Integer();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = [1,2,0,0], k = 34");
        try {
            int[] num = new int[]{1, 2, 0, 0};
            int k = 34;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addToArrayForm(num, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = [2,7,4], k = 181");
        try {
            int[] num = new int[]{2, 7, 4};
            int k = 181;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addToArrayForm(num, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,5,5]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "num = [2,1,5], k = 806");
        try {
            int[] num = new int[]{2, 1, 5};
            int k = 806;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addToArrayForm(num, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,0,2,1]");
        System.out.println();
    }
}

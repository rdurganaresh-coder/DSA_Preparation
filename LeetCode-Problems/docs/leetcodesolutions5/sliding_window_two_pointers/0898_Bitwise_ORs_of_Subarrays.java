import util.*;

class Solution0898_Bitwise_ORs_of_Subarrays {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> ans = new HashSet<>();
        Set<Integer> s = new HashSet<>();
        for (int x : arr) {
            Set<Integer> t = new HashSet<>();
            for (int y : s) {
                t.add(x | y);
            }
            t.add(x);
            ans.addAll(t);
            s = t;
        }
        return ans.size();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0898_Bitwise_ORs_of_Subarrays _tcSol = new Solution0898_Bitwise_ORs_of_Subarrays();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [0]");
        try {
            int[] arr = new int[]{0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarrayBitwiseORs(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [1,1,2]");
        try {
            int[] arr = new int[]{1, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarrayBitwiseORs(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "arr = [1,2,4]");
        try {
            int[] arr = new int[]{1, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarrayBitwiseORs(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}
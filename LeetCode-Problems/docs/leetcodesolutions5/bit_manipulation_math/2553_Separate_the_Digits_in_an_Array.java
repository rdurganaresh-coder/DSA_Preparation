import util.*;

class Solution2553_Separate_the_Digits_in_an_Array {
    public int[] separateDigits(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for (int x : nums) {
            List<Integer> t = new ArrayList<>();
            for (; x > 0; x /= 10) {
                t.add(x % 10);
            }
            Collections.reverse(t);
            res.addAll(t);
        }
        int[] ans = new int[res.size()];
        for (int i = 0; i < ans.length; ++i) {
            ans[i] = res.get(i);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2553_Separate_the_Digits_in_an_Array _tcSol = new Solution2553_Separate_the_Digits_in_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [13,25,83,77]");
        try {
            int[] nums = new int[]{13, 25, 83, 77};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.separateDigits(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3,2,5,8,3,7,7]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [7,1,3,9]");
        try {
            int[] nums = new int[]{7, 1, 3, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.separateDigits(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,1,3,9]");
        System.out.println();
    }
}
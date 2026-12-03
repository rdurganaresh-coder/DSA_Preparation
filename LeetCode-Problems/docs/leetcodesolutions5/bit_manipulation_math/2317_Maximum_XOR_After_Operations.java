import util.*;

class Solution2317_Maximum_XOR_After_Operations {
    public int maximumXOR(int[] nums) {
        int ans = 0;
        for (int x : nums) {
            ans |= x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2317_Maximum_XOR_After_Operations _tcSol = new Solution2317_Maximum_XOR_After_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,2,4,6]");
        try {
            int[] nums = new int[]{3, 2, 4, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumXOR(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,9,2]");
        try {
            int[] nums = new int[]{1, 2, 3, 9, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumXOR(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();
    }
}
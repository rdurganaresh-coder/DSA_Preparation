import util.*;

class Solution1980_Find_Unique_Binary_String {
    public String findDifferentBinaryString(String[] nums) {
        int mask = 0;
        for (var x : nums) {
            int cnt = 0;
            for (int i = 0; i < x.length(); ++i) {
                if (x.charAt(i) == '1') {
                    ++cnt;
                }
            }
            mask |= 1 << cnt;
        }
        for (int i = 0;; ++i) {
            if ((mask >> i & 1) == 0) {
                return "1".repeat(i) + "0".repeat(nums.length - i);
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1980_Find_Unique_Binary_String _tcSol = new Solution1980_Find_Unique_Binary_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [\"01\",\"10\"]");
        try {
            String[] nums = new String[]{"01", "10"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findDifferentBinaryString(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"11\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [\"00\",\"01\"]");
        try {
            String[] nums = new String[]{"00", "01"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findDifferentBinaryString(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"11\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [\"111\",\"011\",\"001\"]");
        try {
            String[] nums = new String[]{"111", "011", "001"};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findDifferentBinaryString(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"101\"");
        System.out.println();
    }
}
import util.*;

class Solution0611_Valid_Triangle_Number {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for (int i = 0, n = nums.length; i < n - 2; ++i) {
            for (int j = i + 1; j < n - 1; ++j) {
                int left = j + 1, right = n;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (nums[mid] >= nums[i] + nums[j]) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                ans += left - j - 1;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0611_Valid_Triangle_Number _tcSol = new Solution0611_Valid_Triangle_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,2,3,4]");
        try {
            int[] nums = new int[]{2, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.triangleNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,2,3,4]");
        try {
            int[] nums = new int[]{4, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.triangleNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}

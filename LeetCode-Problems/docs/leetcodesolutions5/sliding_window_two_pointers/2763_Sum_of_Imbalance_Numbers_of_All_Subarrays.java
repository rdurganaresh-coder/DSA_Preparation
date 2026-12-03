import util.*;

class Solution2763_Sum_of_Imbalance_Numbers_of_All_Subarrays {
    public int sumImbalanceNumbers(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            TreeMap<Integer, Integer> tm = new TreeMap<>();
            int cnt = 0;
            for (int j = i; j < n; ++j) {
                Integer k = tm.ceilingKey(nums[j]);
                if (k != null && k - nums[j] > 1) {
                    ++cnt;
                }
                Integer h = tm.floorKey(nums[j]);
                if (h != null && nums[j] - h > 1) {
                    ++cnt;
                }
                if (h != null && k != null && k - h > 1) {
                    --cnt;
                }
                tm.merge(nums[j], 1, Integer::sum);
                ans += cnt;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2763_Sum_of_Imbalance_Numbers_of_All_Subarrays _tcSol = new Solution2763_Sum_of_Imbalance_Numbers_of_All_Subarrays();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,1,4]");
        try {
            int[] nums = new int[]{2, 3, 1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumImbalanceNumbers(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,3,3,3,5]");
        try {
            int[] nums = new int[]{1, 3, 3, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumImbalanceNumbers(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();
    }
}
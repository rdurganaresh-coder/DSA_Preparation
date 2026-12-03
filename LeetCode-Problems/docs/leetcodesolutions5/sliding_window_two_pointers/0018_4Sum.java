import util.*;

class Solution0018_4Sum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        if (n < 4) {
            return ans;
        }
        Arrays.sort(nums);
        for (int i = 0; i < n - 3; ++i) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < n - 2; ++j) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                int k = j + 1, l = n - 1;
                while (k < l) {
                    long x = (long) nums[i] + nums[j] + nums[k] + nums[l];
                    if (x < target) {
                        ++k;
                    } else if (x > target) {
                        --l;
                    } else {
                        ans.add(List.of(nums[i], nums[j], nums[k++], nums[l--]));
                        while (k < l && nums[k] == nums[k - 1]) {
                            ++k;
                        }
                        while (k < l && nums[l] == nums[l + 1]) {
                            --l;
                        }
                    }
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0018_4Sum _tcSol = new Solution0018_4Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,0,-1,0,-2,2], target = 0");
        try {
            int[] nums = new int[]{1, 0, -1, 0, -2, 2};
            int target = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.fourSum(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,2,2,2,2], target = 8");
        try {
            int[] nums = new int[]{2, 2, 2, 2, 2};
            int target = 8;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.fourSum(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[2,2,2,2]]");
        System.out.println();
    }
}
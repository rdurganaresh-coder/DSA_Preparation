package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;


class Solution3400_Maximum_Number_of_Matching_Indices_After_Right_Shifts {
    public int maximumMatchingIndices(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int ans = 0;
        for (int k = 0; k < n; ++k) {
            int t = 0;
            for (int i = 0; i < n; ++i) {
                if (nums1[(i + k) % n] == nums2[i]) {
                    ++t;
                }
            }
            ans = Math.max(ans, t);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3400_Maximum_Number_of_Matching_Indices_After_Right_Shifts _tcSol = new Solution3400_Maximum_Number_of_Matching_Indices_After_Right_Shifts();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums1 = [3,1,2,3,1,2], nums2 = [1,2,3,1,2,3]");
        try {
            int[] nums1 = new int[]{3, 1, 2, 3, 1, 2};
            int[] nums2 = new int[]{1, 2, 3, 1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumMatchingIndices(nums1, nums2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums1 = [1,4,2,5,3,1], nums2 = [2,3,1,2,4,6]");
        try {
            int[] nums1 = new int[]{1, 4, 2, 5, 3, 1};
            int[] nums2 = new int[]{2, 3, 1, 2, 4, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumMatchingIndices(nums1, nums2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}

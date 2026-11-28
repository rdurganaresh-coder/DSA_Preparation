package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0350_Intersection_of_Two_Arrays_II {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] cnt = new int[1001];
        for (int x : nums1) {
            ++cnt[x];
        }
        List<Integer> ans = new ArrayList<>();
        for (int x : nums2) {
            if (cnt[x]-- > 0) {
                ans.add(x);
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0350_Intersection_of_Two_Arrays_II _tcSol = new Solution0350_Intersection_of_Two_Arrays_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums1 = [1,2,2,1], nums2 = [2,2]");
        try {
            int[] nums1 = new int[]{1, 2, 2, 1};
            int[] nums2 = new int[]{2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.intersect(nums1, nums2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums1 = [4,9,5], nums2 = [9,4,9,8,4]");
        try {
            int[] nums1 = new int[]{4, 9, 5};
            int[] nums2 = new int[]{9, 4, 9, 8, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.intersect(nums1, nums2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,9]");
        System.out.println();
    }
}
package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3164_Find_the_Number_of_Good_Pairs_II {
    public long numberOfPairs(int[] nums1, int[] nums2, int k) {
        Map<Integer, Integer> cnt1 = new HashMap<>();
        for (int x : nums1) {
            if (x % k == 0) {
                cnt1.merge(x / k, 1, Integer::sum);
            }
        }
        if (cnt1.isEmpty()) {
            return 0;
        }
        Map<Integer, Integer> cnt2 = new HashMap<>();
        for (int x : nums2) {
            cnt2.merge(x, 1, Integer::sum);
        }
        long ans = 0;
        int mx = Collections.max(cnt1.keySet());
        for (var e : cnt2.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            int s = 0;
            for (int y = x; y <= mx; y += x) {
                s += cnt1.getOrDefault(y, 0);
            }
            ans += 1L * s * v;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3164_Find_the_Number_of_Good_Pairs_II _tcSol = new Solution3164_Find_the_Number_of_Good_Pairs_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums1 = [1,3,4], nums2 = [1,3,4], k = 1");
        try {
            int[] nums1 = new int[]{1, 3, 4};
            int[] nums2 = new int[]{1, 3, 4};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPairs(nums1, nums2, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums1 = [1,2,4,12], nums2 = [2,4], k = 3");
        try {
            int[] nums1 = new int[]{1, 2, 4, 12};
            int[] nums2 = new int[]{2, 4};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPairs(nums1, nums2, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}
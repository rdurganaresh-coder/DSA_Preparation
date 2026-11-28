package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class FindSumPairs1865 {
    private int[] nums1;
    private int[] nums2;
    private Map<Integer, Integer> cnt = new HashMap<>();

    public FindSumPairs1865(int[] nums1, int[] nums2) {
        this.nums1 = nums1;
        this.nums2 = nums2;
        for (int x : nums2) {
            cnt.merge(x, 1, Integer::sum);
        }
    }

    public void add(int index, int val) {
        cnt.merge(nums2[index], -1, Integer::sum);
        nums2[index] += val;
        cnt.merge(nums2[index], 1, Integer::sum);
    }

    public int count(int tot) {
        int ans = 0;
        for (int x : nums1) {
            ans += cnt.getOrDefault(tot - x, 0);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FindSumPairs\", \"count\", \"add\", \"count\", \"count\", \"add\", \"add\", \"count\"] [[[1, 1, 2, 2, 2, 3], [1, 4, 5, 2, 5, 4]], [7], [3, 2], [8], [4], [0, 1], [1, 1], [7]]");
        try {
            FindSumPairs1865 _o = new FindSumPairs1865(new int[]{1, 1, 2, 2, 2, 3}, new int[]{1, 4, 5, 2, 5, 4});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.count(7)));
            _o.add(3, 2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.count(8)));
            _r.add(LeetCodeUtils.show(_o.count(4)));
            _o.add(0, 1);
            _r.add("null");
            _o.add(1, 1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.count(7)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 8, null, 2, 1, null, null, 11]");
        System.out.println();
    }
}

/**
 * Your FindSumPairs1865 object will be instantiated and called as such:
 * FindSumPairs1865 obj = new FindSumPairs1865(nums1, nums2);
 * obj.add(index,val);
 * int param_2 = obj.count(tot);
 */

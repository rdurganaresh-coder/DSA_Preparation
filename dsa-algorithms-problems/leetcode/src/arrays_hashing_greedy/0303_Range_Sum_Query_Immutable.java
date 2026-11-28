package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class NumArray0303 {
    private int[] s;

    public NumArray0303(int[] nums) {
        int n = nums.length;
        s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return s[right + 1] - s[left];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"NumArray\", \"sumRange\", \"sumRange\", \"sumRange\"] [[[-2, 0, 3, -5, 2, -1]], [0, 2], [2, 5], [0, 5]]");
        try {
            NumArray0303 _o = new NumArray0303(new int[]{-2, 0, 3, -5, 2, -1});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.sumRange(0, 2)));
            _r.add(LeetCodeUtils.show(_o.sumRange(2, 5)));
            _r.add(LeetCodeUtils.show(_o.sumRange(0, 5)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, -1, -3]");
        System.out.println();
    }
}

/**
 * Your NumArray0303 object will be instantiated and called as such:
 * NumArray0303 obj = new NumArray0303(nums);
 * int param_1 = obj.sumRange(left,right);
 */
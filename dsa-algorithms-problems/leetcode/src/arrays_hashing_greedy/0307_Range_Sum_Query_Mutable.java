package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class BinaryIndexedTree0307 {
    private int n;
    private int[] c;

    public BinaryIndexedTree0307(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
}

class NumArray0307 {
    private BinaryIndexedTree0307 tree;

    public NumArray0307(int[] nums) {
        int n = nums.length;
        tree = new BinaryIndexedTree0307(n);
        for (int i = 0; i < n; ++i) {
            tree.update(i + 1, nums[i]);
        }
    }

    public void update(int index, int val) {
        int prev = sumRange(index, index);
        tree.update(index + 1, val - prev);
    }

    public int sumRange(int left, int right) {
        return tree.query(right + 1) - tree.query(left);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"NumArray\", \"sumRange\", \"update\", \"sumRange\"] [[[1, 3, 5]], [0, 2], [1, 2], [0, 2]]");
        try {
            NumArray0307 _o = new NumArray0307(new int[]{1, 3, 5});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.sumRange(0, 2)));
            _o.update(1, 2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.sumRange(0, 2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 9, null, 8]");
        System.out.println();
    }
}

/**
 * Your NumArray0307 object will be instantiated and called as such:
 * NumArray0307 obj = new NumArray0307(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */
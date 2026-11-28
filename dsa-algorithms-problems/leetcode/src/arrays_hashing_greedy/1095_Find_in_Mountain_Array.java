package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;

/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */



class Solution1095_Find_in_Mountain_Array {
    // 1. Nested MountainArray interface (removed `{}` bodies from LeetCode's comment stub)
    interface MountainArray {
        public int get(int index);
        public int length();
    }

    // 2. Concrete MountainArray implementation with a 100-call counter
    static class MountainArrayImpl implements MountainArray {
        private final int[] arr;
        private int callCount = 0;

        public MountainArrayImpl(int[] arr) {
            this.arr = arr;
        }

        @Override
        public int get(int index) {
            callCount++;
            return arr[index];
        }

        @Override
        public int length() {
            return arr.length;
        }

        public int getCallCount() {
            return callCount;
        }
    }

    private MountainArray mountainArr;
    private int target;

    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        int l = 0, r = n - 1;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (mountainArr.get(mid) > mountainArr.get(mid + 1)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        this.mountainArr = mountainArr;
        this.target = target;
        int ans = search(0, l, 1);
        return ans == -1 ? search(l + 1, n - 1, -1) : ans;
    }

    private int search(int l, int r, int k) {
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (k * mountainArr.get(mid) >= k * target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return mountainArr.get(l) == target ? l : -1;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int findInMountainArray(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1095_Find_in_Mountain_Array (unsupported types (int findInMountainArray(...)))");
        try {
            Solution1095_Find_in_Mountain_Array _tcSol = new Solution1095_Find_in_Mountain_Array();
            Object _res = _tcSol.findInMountainArray(0, null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
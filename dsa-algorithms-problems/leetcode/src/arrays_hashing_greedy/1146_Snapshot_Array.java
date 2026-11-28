package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class SnapshotArray1146 {
    private List<int[]>[] arr;
    private int idx;

    public SnapshotArray1146(int length) {
        arr = new List[length];
        Arrays.setAll(arr, k -> new ArrayList<>());
    }

    public void set(int index, int val) {
        arr[index].add(new int[] {idx, val});
    }

    public int snap() {
        return idx++;
    }

    public int get(int index, int snap_id) {
        int l = 0, r = arr[index].size();
        while (l < r) {
            int mid = (l + r) >> 1;
            if (arr[index].get(mid)[0] > snap_id) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        --l;
        return l < 0 ? 0 : arr[index].get(l)[1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"SnapshotArray\",\"set\",\"snap\",\"set\",\"get\"] [[3],[0,5],[],[0,6],[0,0]]");
        try {
            SnapshotArray1146 _o = new SnapshotArray1146(3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.set(0, 5);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.snap()));
            _o.set(0, 6);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(0, 0)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,0,null,5]");
        System.out.println();
    }
}

/**
 * Your SnapshotArray1146 object will be instantiated and called as such:
 * SnapshotArray1146 obj = new SnapshotArray1146(length);
 * obj.set(index,val);
 * int param_2 = obj.snap();
 * int param_3 = obj.get(index,snap_id);
 */
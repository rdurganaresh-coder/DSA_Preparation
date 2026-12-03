import util.*;

class SummaryRanges0352 {
    private TreeMap<Integer, int[]> mp;

    public SummaryRanges0352() {
        mp = new TreeMap<>();
    }

    public void addNum(int val) {
        Integer l = mp.floorKey(val);
        Integer r = mp.ceilingKey(val);
        if (l != null && r != null && mp.get(l)[1] + 1 == val && mp.get(r)[0] - 1 == val) {
            mp.get(l)[1] = mp.get(r)[1];
            mp.remove(r);
        } else if (l != null && val <= mp.get(l)[1] + 1) {
            mp.get(l)[1] = Math.max(val, mp.get(l)[1]);
        } else if (r != null && val >= mp.get(r)[0] - 1) {
            mp.get(r)[0] = Math.min(val, mp.get(r)[0]);
        } else {
            mp.put(val, new int[] {val, val});
        }
    }

    public int[][] getIntervals() {
        int[][] res = new int[mp.size()][2];
        int i = 0;
        for (int[] range : mp.values()) {
            res[i++] = range;
        }
        return res;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"SummaryRanges\", \"addNum\", \"getIntervals\", \"addNum\", \"getIntervals\", \"addNum\", \"getIntervals\", \"addNum\", \"getIntervals\", \"addNum\", \"getIntervals\"] [[], [1], [], [3], [], [7], [], [2], [], [6], []]");
        try {
            SummaryRanges0352 _o = new SummaryRanges0352();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addNum(1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getIntervals()));
            _o.addNum(3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getIntervals()));
            _o.addNum(7);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getIntervals()));
            _o.addNum(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getIntervals()));
            _o.addNum(6);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getIntervals()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, [[1, 1]], null, [[1, 1], [3, 3]], null, [[1, 1], [3, 3], [7, 7]], null, [[1, 3], [7, 7]], null, [[1, 3], [6, 7]]]");
        System.out.println();
    }
}

/**
 * Your SummaryRanges0352 object will be instantiated and called as such:
 * SummaryRanges0352 obj = new SummaryRanges0352();
 * obj.addNum(val);
 * int[][] param_2 = obj.getIntervals();
 */
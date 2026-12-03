import util.*;

class TwoSum0170 {
    private Map<Integer, Integer> cnt = new HashMap<>();

    public TwoSum0170() {
    }

    public void add(int number) {
        cnt.merge(number, 1, Integer::sum);
    }

    public boolean find(int value) {
        for (var e : cnt.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            int y = value - x;
            if (cnt.containsKey(y) && (x != y || v > 1)) {
                return true;
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TwoSum\", \"add\", \"add\", \"add\", \"find\", \"find\"] [[], [1], [3], [5], [4], [7]]");
        try {
            TwoSum0170 _o = new TwoSum0170();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.add(1);
            _r.add("null");
            _o.add(3);
            _r.add("null");
            _o.add(5);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.find(4)));
            _r.add(LeetCodeUtils.show(_o.find(7)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, true, false]");
        System.out.println();
    }
}

/**
 * Your TwoSum0170 object will be instantiated and called as such:
 * TwoSum0170 obj = new TwoSum0170();
 * obj.add(number);
 * boolean param_2 = obj.find(value);
 */
import util.*;

class NumberContainers2349 {
    private Map<Integer, Integer> d = new HashMap<>();
    private Map<Integer, TreeSet<Integer>> g = new HashMap<>();

    public NumberContainers2349() {
    }

    public void change(int index, int number) {
        if (d.containsKey(index)) {
            int oldNumber = d.get(index);
            g.get(oldNumber).remove(index);
        }
        d.put(index, number);
        g.computeIfAbsent(number, k -> new TreeSet<>()).add(index);
    }

    public int find(int number) {
        var ids = g.get(number);
        return ids == null || ids.isEmpty() ? -1 : ids.first();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"NumberContainers\", \"find\", \"change\", \"change\", \"change\", \"change\", \"find\", \"change\", \"find\"] [[], [10], [2, 10], [1, 10], [3, 10], [5, 10], [10], [1, 20], [10]]");
        try {
            NumberContainers2349 _o = new NumberContainers2349();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.find(10)));
            _o.change(2, 10);
            _r.add("null");
            _o.change(1, 10);
            _r.add("null");
            _o.change(3, 10);
            _r.add("null");
            _o.change(5, 10);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.find(10)));
            _o.change(1, 20);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.find(10)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, -1, null, null, null, null, 1, null, 2]");
        System.out.println();
    }
}

/**
 * Your NumberContainers2349 object will be instantiated and called as such:
 * NumberContainers2349 obj = new NumberContainers2349();
 * obj.change(index,number);
 * int param_2 = obj.find(number);
 */
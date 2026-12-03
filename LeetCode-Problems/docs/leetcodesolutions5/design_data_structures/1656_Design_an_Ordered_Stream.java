import util.*;

class OrderedStream1656 {
    private int ptr = 1;
    private String[] data;

    public OrderedStream1656(int n) {
        data = new String[n + 1];
    }

    public List<String> insert(int idKey, String value) {
        data[idKey] = value;
        List<String> ans = new ArrayList<>();
        while (ptr < data.length && data[ptr] != null) {
            ans.add(data[ptr++]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"OrderedStream\", \"insert\", \"insert\", \"insert\", \"insert\", \"insert\"] [[5], [3, \"ccccc\"], [1, \"aaaaa\"], [2, \"bbbbb\"], [5, \"eeeee\"], [4, \"ddddd\"]]");
        try {
            OrderedStream1656 _o = new OrderedStream1656(5);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.insert(3, "ccccc")));
            _r.add(LeetCodeUtils.show(_o.insert(1, "aaaaa")));
            _r.add(LeetCodeUtils.show(_o.insert(2, "bbbbb")));
            _r.add(LeetCodeUtils.show(_o.insert(5, "eeeee")));
            _r.add(LeetCodeUtils.show(_o.insert(4, "ddddd")));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, [], [\"aaaaa\"], [\"bbbbb\", \"ccccc\"], [], [\"ddddd\", \"eeeee\"]]");
        System.out.println();
    }
}

/**
 * Your OrderedStream1656 object will be instantiated and called as such:
 * OrderedStream1656 obj = new OrderedStream1656(n);
 * List<String> param_1 = obj.insert(idKey,value);
 */

import util.*;

class ProductOfNumbers1352 {
    private List<Integer> s = new ArrayList<>();

    public ProductOfNumbers1352() {
        s.add(1);
    }

    public void add(int num) {
        if (num == 0) {
            s.clear();
            s.add(1);
            return;
        }
        s.add(s.get(s.size() - 1) * num);
    }

    public int getProduct(int k) {
        int n = s.size();
        return n <= k ? 0 : s.get(n - 1) / s.get(n - k - 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"ProductOfNumbers\",\"add\",\"add\",\"add\",\"add\",\"add\",\"getProduct\",\"getProduct\",\"getProduct\",\"add\",\"getProduct\"] [[],[3],[0],[2],[5],[4],[2],[3],[4],[8],[2]]");
        try {
            ProductOfNumbers1352 _o = new ProductOfNumbers1352();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.add(3);
            _r.add("null");
            _o.add(0);
            _r.add("null");
            _o.add(2);
            _r.add("null");
            _o.add(5);
            _r.add("null");
            _o.add(4);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getProduct(2)));
            _r.add(LeetCodeUtils.show(_o.getProduct(3)));
            _r.add(LeetCodeUtils.show(_o.getProduct(4)));
            _o.add(8);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getProduct(2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,null,null,null,null,20,40,0,null,32]");
        System.out.println();
    }
}

/**
 * Your ProductOfNumbers1352 object will be instantiated and called as such:
 * ProductOfNumbers1352 obj = new ProductOfNumbers1352();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */
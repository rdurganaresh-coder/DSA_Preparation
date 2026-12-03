import util.*;

class KthLargest0703 {
    private PriorityQueue<Integer> minQ;
    private int k;

    public KthLargest0703(int k, int[] nums) {
        this.k = k;
        minQ = new PriorityQueue<>(k);
        for (int x : nums) {
            add(x);
        }
    }

    public int add(int val) {
        minQ.offer(val);
        if (minQ.size() > k) {
            minQ.poll();
        }
        return minQ.peek();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"KthLargest\", \"add\", \"add\", \"add\", \"add\", \"add\"] [[3, [4, 5, 8, 2]], [3], [5], [10], [9], [4]]");
        try {
            KthLargest0703 _o = new KthLargest0703(3, new int[]{4, 5, 8, 2});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.add(3)));
            _r.add(LeetCodeUtils.show(_o.add(5)));
            _r.add(LeetCodeUtils.show(_o.add(10)));
            _r.add(LeetCodeUtils.show(_o.add(9)));
            _r.add(LeetCodeUtils.show(_o.add(4)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 4, 5, 5, 8, 8]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"KthLargest\", \"add\", \"add\", \"add\", \"add\"] [[4, [7, 7, 7, 7, 8, 3]], [2], [10], [9], [9]]");
        try {
            KthLargest0703 _o = new KthLargest0703(4, new int[]{7, 7, 7, 7, 8, 3});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.add(2)));
            _r.add(LeetCodeUtils.show(_o.add(10)));
            _r.add(LeetCodeUtils.show(_o.add(9)));
            _r.add(LeetCodeUtils.show(_o.add(9)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 7, 7, 7, 8]");
        System.out.println();
    }
}

/**
 * Your KthLargest0703 object will be instantiated and called as such:
 * KthLargest0703 obj = new KthLargest0703(k, nums);
 * int param_1 = obj.add(val);
 */
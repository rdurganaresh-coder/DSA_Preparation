import util.*;

class MedianFinder0295 {
    private PriorityQueue<Integer> minQ = new PriorityQueue<>();
    private PriorityQueue<Integer> maxQ = new PriorityQueue<>(Collections.reverseOrder());

    public MedianFinder0295() {
    }

    public void addNum(int num) {
        maxQ.offer(num);
        minQ.offer(maxQ.poll());
        if (minQ.size() - maxQ.size() > 1) {
            maxQ.offer(minQ.poll());
        }
    }

    public double findMedian() {
        return minQ.size() == maxQ.size() ? (minQ.peek() + maxQ.peek()) / 2.0 : minQ.peek();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MedianFinder\", \"addNum\", \"addNum\", \"findMedian\", \"addNum\", \"findMedian\"] [[], [1], [2], [], [3], []]");
        try {
            MedianFinder0295 _o = new MedianFinder0295();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addNum(1);
            _r.add("null");
            _o.addNum(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.findMedian()));
            _o.addNum(3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.findMedian()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 1.5, null, 2.0]");
        System.out.println();
    }
}

/**
 * Your MedianFinder0295 object will be instantiated and called as such:
 * MedianFinder0295 obj = new MedianFinder0295();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */

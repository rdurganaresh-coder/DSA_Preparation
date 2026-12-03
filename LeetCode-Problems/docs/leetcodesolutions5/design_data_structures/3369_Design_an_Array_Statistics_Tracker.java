import util.*;

class MedianFinder3369 {
    private final PriorityQueue<Integer> small = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> large = new PriorityQueue<>();
    private final Map<Integer, Integer> delayed = new HashMap<>();
    private int smallSize;
    private int largeSize;

    public void addNum(int num) {
        if (small.isEmpty() || num <= small.peek()) {
            small.offer(num);
            ++smallSize;
        } else {
            large.offer(num);
            ++largeSize;
        }
        rebalance();
    }

    public Integer findMedian() {
        return smallSize == largeSize ? large.peek() : small.peek();
    }

    public void removeNum(int num) {
        delayed.merge(num, 1, Integer::sum);
        if (num <= small.peek()) {
            --smallSize;
            if (num == small.peek()) {
                prune(small);
            }
        } else {
            --largeSize;
            if (num == large.peek()) {
                prune(large);
            }
        }
        rebalance();
    }

    private void prune(PriorityQueue<Integer> pq) {
        while (!pq.isEmpty() && delayed.containsKey(pq.peek())) {
            if (delayed.merge(pq.peek(), -1, Integer::sum) == 0) {
                delayed.remove(pq.peek());
            }
            pq.poll();
        }
    }

    private void rebalance() {
        if (smallSize > largeSize + 1) {
            large.offer(small.poll());
            --smallSize;
            ++largeSize;
            prune(small);
        } else if (smallSize < largeSize) {
            small.offer(large.poll());
            --largeSize;
            ++smallSize;
            prune(large);
        }
    }
}

class StatisticsTracker3369 {
    private final Deque<Integer> q = new ArrayDeque<>();
    private long s;
    private final Map<Integer, Integer> cnt = new HashMap<>();
    private final MedianFinder3369 medianFinder = new MedianFinder3369();
    private final TreeSet<int[]> ts
        = new TreeSet<>((a, b) -> a[1] == b[1] ? a[0] - b[0] : b[1] - a[1]);

    public StatisticsTracker3369() {
    }

    public void addNumber(int number) {
        q.offerLast(number);
        s += number;
        ts.remove(new int[] {number, cnt.getOrDefault(number, 0)});
        cnt.merge(number, 1, Integer::sum);
        medianFinder.addNum(number);
        ts.add(new int[] {number, cnt.get(number)});
    }

    public void removeFirstAddedNumber() {
        int number = q.pollFirst();
        s -= number;
        ts.remove(new int[] {number, cnt.get(number)});
        cnt.merge(number, -1, Integer::sum);
        medianFinder.removeNum(number);
        ts.add(new int[] {number, cnt.get(number)});
    }

    public int getMean() {
        return (int) (s / q.size());
    }

    public int getMedian() {
        return medianFinder.findMedian();
    }

    public int getMode() {
        return ts.first()[0];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"StatisticsTracker\", \"addNumber\", \"addNumber\", \"addNumber\", \"addNumber\", \"getMean\", \"getMedian\", \"getMode\", \"removeFirstAddedNumber\", \"getMode\"] [[], [4], [4], [2], [3], [], [], [], [], []]");
        try {
            StatisticsTracker3369 _o = new StatisticsTracker3369();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addNumber(4);
            _r.add("null");
            _o.addNumber(4);
            _r.add("null");
            _o.addNumber(2);
            _r.add("null");
            _o.addNumber(3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getMean()));
            _r.add(LeetCodeUtils.show(_o.getMedian()));
            _r.add(LeetCodeUtils.show(_o.getMode()));
            _o.removeFirstAddedNumber();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getMode()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, null, 3, 4, 4, null, 2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"StatisticsTracker\", \"addNumber\", \"addNumber\", \"getMean\", \"removeFirstAddedNumber\", \"addNumber\", \"addNumber\", \"removeFirstAddedNumber\", \"getMedian\", \"addNumber\", \"getMode\"] [[], [9], [5], [], [], [5], [6], [], [], [8], []]");
        try {
            StatisticsTracker3369 _o = new StatisticsTracker3369();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addNumber(9);
            _r.add("null");
            _o.addNumber(5);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getMean()));
            _o.removeFirstAddedNumber();
            _r.add("null");
            _o.addNumber(5);
            _r.add("null");
            _o.addNumber(6);
            _r.add("null");
            _o.removeFirstAddedNumber();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getMedian()));
            _o.addNumber(8);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getMode()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 7, null, null, null, null, 6, null, 5]");
        System.out.println();
    }
}

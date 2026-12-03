import util.*;

class Router3508 {
    private int lim;
    private Set<Key> vis = new HashSet<>();
    private Deque<int[]> q = new ArrayDeque<>();
    private Map<Integer, Integer> idx = new HashMap<>();
    private Map<Integer, List<Integer>> d = new HashMap<>();

    public Router3508(int memoryLimit) {
        this.lim = memoryLimit;
    }

    public boolean addPacket(int source, int destination, int timestamp) {
        Key x = f(source, destination, timestamp);
        if (vis.contains(x)) {
            return false;
        }
        vis.add(x);
        if (q.size() >= lim) {
            forwardPacket();
        }
        q.offer(new int[] {source, destination, timestamp});
        d.computeIfAbsent(destination, k -> new ArrayList<>()).add(timestamp);
        return true;
    }

    public int[] forwardPacket() {
        if (q.isEmpty()) {
            return new int[] {};
        }
        int[] packet = q.poll();
        int s = packet[0], d_ = packet[1], t = packet[2];
        vis.remove(f(s, d_, t));
        idx.merge(d_, 1, Integer::sum);
        return new int[] {s, d_, t};
    }

    private Key f(int a, int b, int c) {
        return new Key(a, b, c);
    }

    private record Key(int a, int b, int c) {}

    public int getCount(int destination, int startTime, int endTime) {
        List<Integer> ls = d.getOrDefault(destination, List.of());
        int k = idx.getOrDefault(destination, 0);
        int i = lowerBound(ls, startTime, k);
        int j = lowerBound(ls, endTime + 1, k);
        return j - i;
    }

    private int lowerBound(List<Integer> list, int target, int fromIndex) {
        int l = fromIndex, r = list.size();
        while (l < r) {
            int m = (l + r) >>> 1;
            if (list.get(m) < target) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Router\", \"addPacket\", \"addPacket\", \"addPacket\", \"addPacket\", \"addPacket\", \"forwardPacket\", \"addPacket\", \"getCount\"] [[3], [1, 4, 90], [2, 5, 90], [1, 4, 90], [3, 5, 95], [4, 5, 105], [], [5, 2, 110], [5, 100, 110]]");
        try {
            Router3508 _o = new Router3508(3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.addPacket(1, 4, 90)));
            _r.add(LeetCodeUtils.show(_o.addPacket(2, 5, 90)));
            _r.add(LeetCodeUtils.show(_o.addPacket(1, 4, 90)));
            _r.add(LeetCodeUtils.show(_o.addPacket(3, 5, 95)));
            _r.add(LeetCodeUtils.show(_o.addPacket(4, 5, 105)));
            _r.add(LeetCodeUtils.show(_o.forwardPacket()));
            _r.add(LeetCodeUtils.show(_o.addPacket(5, 2, 110)));
            _r.add(LeetCodeUtils.show(_o.getCount(5, 100, 110)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, true, false, true, true, [2, 5, 90], true, 1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"Router\", \"addPacket\", \"forwardPacket\", \"forwardPacket\"] [[2], [7, 4, 90], [], []]");
        try {
            Router3508 _o = new Router3508(2);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.addPacket(7, 4, 90)));
            _r.add(LeetCodeUtils.show(_o.forwardPacket()));
            _r.add(LeetCodeUtils.show(_o.forwardPacket()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, [7, 4, 90], []]");
        System.out.println();
    }
}

/**
 * Your Router3508 object will be instantiated and called as such:
 * Router3508 obj = new Router3508(memoryLimit);
 * boolean param_1 = obj.addPacket(source,destination,timestamp);
 * int[] param_2 = obj.forwardPacket();
 * int param_3 = obj.getCount(destination,startTime,endTime);
 */

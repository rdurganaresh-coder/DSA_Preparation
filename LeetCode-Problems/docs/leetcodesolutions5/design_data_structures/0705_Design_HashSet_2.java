import util.*;

class MyHashSet0705_2 {
    private static final int SIZE = 1000;
    private LinkedList[] data;

    public MyHashSet0705_2() {
        data = new LinkedList[SIZE];
        for (int i = 0; i < SIZE; ++i) {
            data[i] = new LinkedList<Integer>();
        }
    }

    public void add(int key) {
        if (contains(key)) {
            return;
        }
        int idx = hash(key);
        data[idx].addFirst(key);
    }

    public void remove(int key) {
        if (!contains(key)) {
            return;
        }
        int idx = hash(key);
        data[idx].remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        int idx = hash(key);
        Iterator<Integer> it = data[idx].iterator();
        while (it.hasNext()) {
            Integer e = it.next();
            if (e == key) {
                return true;
            }
        }
        return false;
    }

    private int hash(int key) {
        return key % SIZE;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyHashSet\", \"add\", \"add\", \"contains\", \"contains\", \"add\", \"contains\", \"remove\", \"contains\"] [[], [1], [2], [1], [3], [2], [2], [2], [2]]");
        try {
            MyHashSet0705_2 _o = new MyHashSet0705_2();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.add(1);
            _r.add("null");
            _o.add(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.contains(1)));
            _r.add(LeetCodeUtils.show(_o.contains(3)));
            _o.add(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.contains(2)));
            _o.remove(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.contains(2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, true, false, null, true, null, false]");
        System.out.println();
    }
}

/**
 * Your MyHashSet0705_2 object will be instantiated and called as such:
 * MyHashSet0705_2 obj = new MyHashSet0705_2();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */
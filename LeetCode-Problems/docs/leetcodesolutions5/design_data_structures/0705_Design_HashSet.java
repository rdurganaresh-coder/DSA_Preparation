import util.*;

class MyHashSet0705 {
    private boolean[] data = new boolean[1000001];

    public MyHashSet0705() {
    }

    public void add(int key) {
        data[key] = true;
    }

    public void remove(int key) {
        data[key] = false;
    }

    public boolean contains(int key) {
        return data[key];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyHashSet\", \"add\", \"add\", \"contains\", \"contains\", \"add\", \"contains\", \"remove\", \"contains\"] [[], [1], [2], [1], [3], [2], [2], [2], [2]]");
        try {
            MyHashSet0705 _o = new MyHashSet0705();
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
 * Your MyHashSet0705 object will be instantiated and called as such:
 * MyHashSet0705 obj = new MyHashSet0705();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */
import util.*;

class MyHashMap0706 {
    private int[] data = new int[1000001];

    public MyHashMap0706() {
        Arrays.fill(data, -1);
    }

    public void put(int key, int value) {
        data[key] = value;
    }

    public int get(int key) {
        return data[key];
    }

    public void remove(int key) {
        data[key] = -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyHashMap\", \"put\", \"put\", \"get\", \"get\", \"put\", \"get\", \"remove\", \"get\"] [[], [1, 1], [2, 2], [1], [3], [2, 1], [2], [2], [2]]");
        try {
            MyHashMap0706 _o = new MyHashMap0706();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.put(1, 1);
            _r.add("null");
            _o.put(2, 2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(1)));
            _r.add(LeetCodeUtils.show(_o.get(3)));
            _o.put(2, 1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(2)));
            _o.remove(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 1, -1, null, 1, null, -1]");
        System.out.println();
    }
}

/**
 * Your MyHashMap0706 object will be instantiated and called as such:
 * MyHashMap0706 obj = new MyHashMap0706();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */
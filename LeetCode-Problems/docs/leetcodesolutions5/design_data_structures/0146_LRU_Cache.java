import util.*;

class Node0146 {
    int key, val;
    Node0146 prev, next;

    Node0146() {
    }

    Node0146(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

class LRUCache0146 {
    private int size;
    private int capacity;
    private Node0146 head = new Node0146();
    private Node0146 tail = new Node0146();
    private Map<Integer, Node0146> cache = new HashMap<>();

    public LRUCache0146(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }
        Node0146 node = cache.get(key);
        removeNode(node);
        addToHead(node);
        return node.val;
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            Node0146 node = cache.get(key);
            removeNode(node);
            node.val = value;
            addToHead(node);
        } else {
            Node0146 node = new Node0146(key, value);
            cache.put(key, node);
            addToHead(node);
            if (++size > capacity) {
                node = tail.prev;
                cache.remove(node.key);
                removeNode(node);
                --size;
            }
        }
    }

    private void removeNode(Node0146 node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToHead(Node0146 node) {
        node.next = head.next;
        node.prev = head;
        head.next = node;
        node.next.prev = node;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"LRUCache\", \"put\", \"put\", \"get\", \"put\", \"get\", \"put\", \"get\", \"get\", \"get\"] [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]");
        try {
            LRUCache0146 _o = new LRUCache0146(2);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.put(1, 1);
            _r.add("null");
            _o.put(2, 2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(1)));
            _o.put(3, 3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(2)));
            _o.put(4, 4);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(1)));
            _r.add(LeetCodeUtils.show(_o.get(3)));
            _r.add(LeetCodeUtils.show(_o.get(4)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 1, null, -1, null, -1, 3, 4]");
        System.out.println();
    }
}

/**
 * Your LRUCache0146 object will be instantiated and called as such:
 * LRUCache0146 obj = new LRUCache0146(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */

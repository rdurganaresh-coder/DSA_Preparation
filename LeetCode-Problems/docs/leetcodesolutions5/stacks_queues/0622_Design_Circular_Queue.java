import util.*;

class MyCircularQueue0622 {
    private int[] q;
    private int front;
    private int size;
    private int capacity;

    public MyCircularQueue0622(int k) {
        q = new int[k];
        capacity = k;
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }
        int idx = (front + size) % capacity;
        q[idx] = value;
        ++size;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }
        front = (front + 1) % capacity;
        --size;
        return true;
    }

    public int Front() {
        if (isEmpty()) {
            return -1;
        }
        return q[front];
    }

    public int Rear() {
        if (isEmpty()) {
            return -1;
        }
        int idx = (front + size - 1) % capacity;
        return q[idx];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyCircularQueue\", \"enQueue\", \"enQueue\", \"enQueue\", \"enQueue\", \"Rear\", \"isFull\", \"deQueue\", \"enQueue\", \"Rear\"] [[3], [1], [2], [3], [4], [], [], [], [4], []]");
        try {
            MyCircularQueue0622 _o = new MyCircularQueue0622(3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.enQueue(1)));
            _r.add(LeetCodeUtils.show(_o.enQueue(2)));
            _r.add(LeetCodeUtils.show(_o.enQueue(3)));
            _r.add(LeetCodeUtils.show(_o.enQueue(4)));
            _r.add(LeetCodeUtils.show(_o.Rear()));
            _r.add(LeetCodeUtils.show(_o.isFull()));
            _r.add(LeetCodeUtils.show(_o.deQueue()));
            _r.add(LeetCodeUtils.show(_o.enQueue(4)));
            _r.add(LeetCodeUtils.show(_o.Rear()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, true, true, false, 3, true, true, true, 4]");
        System.out.println();
    }
}

/**
 * Your MyCircularQueue0622 object will be instantiated and called as such:
 * MyCircularQueue0622 obj = new MyCircularQueue0622(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */
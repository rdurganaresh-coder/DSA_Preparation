import util.*;

class TaskManager3408 {
    private final Map<Integer, int[]> d = new HashMap<>();
    private final TreeSet<int[]> st = new TreeSet<>((a, b) -> {
        if (a[0] == b[0]) {
            return b[1] - a[1];
        }
        return b[0] - a[0];
    });

    public TaskManager3408(List<List<Integer>> tasks) {
        for (var task : tasks) {
            add(task.get(0), task.get(1), task.get(2));
        }
    }

    public void add(int userId, int taskId, int priority) {
        d.put(taskId, new int[] {userId, priority});
        st.add(new int[] {priority, taskId});
    }

    public void edit(int taskId, int newPriority) {
        var e = d.get(taskId);
        int userId = e[0], priority = e[1];
        st.remove(new int[] {priority, taskId});
        st.add(new int[] {newPriority, taskId});
        d.put(taskId, new int[] {userId, newPriority});
    }

    public void rmv(int taskId) {
        var e = d.remove(taskId);
        int priority = e[1];
        st.remove(new int[] {priority, taskId});
    }

    public int execTop() {
        if (st.isEmpty()) {
            return -1;
        }
        var e = st.pollFirst();
        var t = d.remove(e[1]);
        return t[0];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TaskManager\", \"add\", \"edit\", \"execTop\", \"rmv\", \"add\", \"execTop\"] [[[[1, 101, 10], [2, 102, 20], [3, 103, 15]]], [4, 104, 5], [102, 8], [], [101], [5, 105, 15], []]");
        try {
            TaskManager3408 _o = new TaskManager3408(LeetCodeUtils.list(LeetCodeUtils.list(1, 101, 10), LeetCodeUtils.list(2, 102, 20), LeetCodeUtils.list(3, 103, 15)));
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.add(4, 104, 5);
            _r.add("null");
            _o.edit(102, 8);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.execTop()));
            _o.rmv(101);
            _r.add("null");
            _o.add(5, 105, 15);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.execTop()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 3, null, null, 5]");
        System.out.println();
    }
}

/**
 * Your TaskManager3408 object will be instantiated and called as such:
 * TaskManager3408 obj = new TaskManager3408(tasks);
 * obj.add(userId,taskId,priority);
 * obj.edit(taskId,newPriority);
 * obj.rmv(taskId);
 * int param_4 = obj.execTop();
 */

import util.*;

class Task2590 {
    int taskId;
    String taskName;
    int dueDate;
    Set<String> tags;
    boolean finish;

    public Task2590(int taskId, String taskName, int dueDate, Set<String> tags) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.tags = tags;
    }
}

class TodoList2590 {
    private int i = 1;
    private Map<Integer, TreeSet<Task2590>> tasks = new HashMap<>();

    public TodoList2590() {
    }

    public int addTask(int userId, String taskDescription, int dueDate, List<String> tags) {
        Task2590 task = new Task2590(i++, taskDescription, dueDate, new HashSet<>(tags));
        tasks.computeIfAbsent(userId, k -> new TreeSet<>(Comparator.comparingInt(a -> a.dueDate)))
            .add(task);
        return task.taskId;
    }

    public List<String> getAllTasks(int userId) {
        List<String> ans = new ArrayList<>();
        if (tasks.containsKey(userId)) {
            for (Task2590 task : tasks.get(userId)) {
                if (!task.finish) {
                    ans.add(task.taskName);
                }
            }
        }
        return ans;
    }

    public List<String> getTasksForTag(int userId, String tag) {
        List<String> ans = new ArrayList<>();
        if (tasks.containsKey(userId)) {
            for (Task2590 task : tasks.get(userId)) {
                if (task.tags.contains(tag) && !task.finish) {
                    ans.add(task.taskName);
                }
            }
        }
        return ans;
    }

    public void completeTask(int userId, int taskId) {
        if (tasks.containsKey(userId)) {
            for (Task2590 task : tasks.get(userId)) {
                if (task.taskId == taskId) {
                    task.finish = true;
                    break;
                }
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"TodoList\", \"addTask\", \"addTask\", \"getAllTasks\", \"getAllTasks\", \"addTask\", \"getTasksForTag\", \"completeTask\", \"completeTask\", \"getTasksForTag\", \"getAllTasks\"] [[], [1, \"Task1\", 50, []], [1, \"Task2\", 100, [\"P1\"]], [1], [5], [1, \"Task3\", 30, [\"P1\"]], [1, \"P1\"], [5, 1], [1, 2], [1, \"P1\"], [1]]");
        try {
            TodoList2590 _o = new TodoList2590();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.addTask(1, "Task1", 50, LeetCodeUtils.list())));
            _r.add(LeetCodeUtils.show(_o.addTask(1, "Task2", 100, LeetCodeUtils.list("P1"))));
            _r.add(LeetCodeUtils.show(_o.getAllTasks(1)));
            _r.add(LeetCodeUtils.show(_o.getAllTasks(5)));
            _r.add(LeetCodeUtils.show(_o.addTask(1, "Task3", 30, LeetCodeUtils.list("P1"))));
            _r.add(LeetCodeUtils.show(_o.getTasksForTag(1, "P1")));
            _o.completeTask(5, 1);
            _r.add("null");
            _o.completeTask(1, 2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getTasksForTag(1, "P1")));
            _r.add(LeetCodeUtils.show(_o.getAllTasks(1)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, 2, [\"Task1\", \"Task2\"], [], 3, [\"Task3\", \"Task2\"], null, null, [\"Task3\"], [\"Task3\", \"Task1\"]]");
        System.out.println();
    }
}

/**
 * Your TodoList2590 object will be instantiated and called as such:
 * TodoList2590 obj = new TodoList2590();
 * int param_1 = obj.addTask(userId,taskDescription,dueDate,tags);
 * List<String> param_2 = obj.getAllTasks(userId);
 * List<String> param_3 = obj.getTasksForTag(userId,tag);
 * obj.completeTask(userId,taskId);
 */
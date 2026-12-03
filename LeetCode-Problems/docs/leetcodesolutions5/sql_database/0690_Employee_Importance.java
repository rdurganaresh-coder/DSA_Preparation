/*
// Definition for Employee.
import util.*;

class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/

class Solution0690_Employee_Importance {
    private final Map<Integer, Employee> d = new HashMap<>();

    public int getImportance(List<Employee> employees, int id) {
        for (var e : employees) {
            d.put(e.id, e);
        }
        return dfs(id);
    }

    private int dfs(int i) {
        Employee e = d.get(i);
        int s = e.importance;
        for (int j : e.subordinates) {
            s += dfs(j);
        }
        return s;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int getImportance(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0690_Employee_Importance (unsupported types (int getImportance(...)))");
        try {
            Solution0690_Employee_Importance _tcSol = new Solution0690_Employee_Importance();
            Object _res = _tcSol.getImportance(new java.util.ArrayList<>(), 0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
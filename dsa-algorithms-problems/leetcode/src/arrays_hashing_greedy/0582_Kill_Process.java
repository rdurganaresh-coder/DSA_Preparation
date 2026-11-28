package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.*;

class Solution0582_Kill_Process {
    private Map<Integer, List<Integer>> g = new HashMap<>();
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> killProcess(List<Integer> pid, List<Integer> ppid, int kill) {
        int n = pid.size();
        for (int i = 0; i < n; ++i) {
            g.computeIfAbsent(ppid.get(i), k -> new ArrayList<>()).add(pid.get(i));
        }
        dfs(kill);
        return ans;
    }

    private void dfs(int i) {
        ans.add(i);
        for (int j : g.getOrDefault(i, Collections.emptyList())) {
            dfs(j);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0582_Kill_Process _tcSol = new Solution0582_Kill_Process();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "pid = [1,3,10,5], ppid = [3,0,5,3], kill = 5");
        try {
            List<Integer> pid = LeetCodeUtils.list(1, 3, 10, 5);
            List<Integer> ppid = LeetCodeUtils.list(3, 0, 5, 3);
            int kill = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.killProcess(pid, ppid, kill)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,10]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "pid = [1], ppid = [0], kill = 1");
        try {
            List<Integer> pid = LeetCodeUtils.list(1);
            List<Integer> ppid = LeetCodeUtils.list(0);
            int kill = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.killProcess(pid, ppid, kill)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();
    }
}

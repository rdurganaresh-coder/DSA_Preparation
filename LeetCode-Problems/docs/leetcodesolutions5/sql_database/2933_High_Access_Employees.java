import util.*;

class Solution2933_High_Access_Employees {
    public List<String> findHighAccessEmployees(List<List<String>> access_times) {
        Map<String, List<Integer>> d = new HashMap<>();
        for (var e : access_times) {
            String name = e.get(0), s = e.get(1);
            int t = Integer.valueOf(s.substring(0, 2)) * 60 + Integer.valueOf(s.substring(2));
            d.computeIfAbsent(name, k -> new ArrayList<>()).add(t);
        }
        List<String> ans = new ArrayList<>();
        for (var e : d.entrySet()) {
            String name = e.getKey();
            var ts = e.getValue();
            Collections.sort(ts);
            for (int i = 2; i < ts.size(); ++i) {
                if (ts.get(i) - ts.get(i - 2) < 60) {
                    ans.add(name);
                    break;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2933_High_Access_Employees _tcSol = new Solution2933_High_Access_Employees();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "access_times = [[\"a\",\"0549\"],[\"b\",\"0457\"],[\"a\",\"0532\"],[\"a\",\"0621\"],[\"b\",\"0540\"]]");
        try {
            List<List<String>> access_times = LeetCodeUtils.list(LeetCodeUtils.list("a", "0549"), LeetCodeUtils.list("b", "0457"), LeetCodeUtils.list("a", "0532"), LeetCodeUtils.list("a", "0621"), LeetCodeUtils.list("b", "0540"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findHighAccessEmployees(access_times)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"a\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "access_times = [[\"d\",\"0002\"],[\"c\",\"0808\"],[\"c\",\"0829\"],[\"e\",\"0215\"],[\"d\",\"1508\"],[\"d\",\"1444\"],[\"d\",\"1410\"],[\"c\",\"0809\"]]");
        try {
            List<List<String>> access_times = LeetCodeUtils.list(LeetCodeUtils.list("d", "0002"), LeetCodeUtils.list("c", "0808"), LeetCodeUtils.list("c", "0829"), LeetCodeUtils.list("e", "0215"), LeetCodeUtils.list("d", "1508"), LeetCodeUtils.list("d", "1444"), LeetCodeUtils.list("d", "1410"), LeetCodeUtils.list("c", "0809"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findHighAccessEmployees(access_times)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"c\",\"d\"]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "access_times = [[\"cd\",\"1025\"],[\"ab\",\"1025\"],[\"cd\",\"1046\"],[\"cd\",\"1055\"],[\"ab\",\"1124\"],[\"ab\",\"1120\"]]");
        try {
            List<List<String>> access_times = LeetCodeUtils.list(LeetCodeUtils.list("cd", "1025"), LeetCodeUtils.list("ab", "1025"), LeetCodeUtils.list("cd", "1046"), LeetCodeUtils.list("cd", "1055"), LeetCodeUtils.list("ab", "1124"), LeetCodeUtils.list("ab", "1120"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findHighAccessEmployees(access_times)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"ab\",\"cd\"]");
        System.out.println();
    }
}
import util.*;

class Solution1436_Destination_City {
    public String destCity(List<List<String>> paths) {
        Set<String> s = new HashSet<>();
        for (var p : paths) {
            s.add(p.get(0));
        }
        for (int i = 0;; ++i) {
            var b = paths.get(i).get(1);
            if (!s.contains(b)) {
                return b;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1436_Destination_City _tcSol = new Solution1436_Destination_City();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "paths = [[\"London\",\"New York\"],[\"New York\",\"Lima\"],[\"Lima\",\"Sao Paulo\"]]");
        try {
            List<List<String>> paths = LeetCodeUtils.list(LeetCodeUtils.list("London", "New York"), LeetCodeUtils.list("New York", "Lima"), LeetCodeUtils.list("Lima", "Sao Paulo"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.destCity(paths)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Sao Paulo\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "paths = [[\"B\",\"C\"],[\"D\",\"B\"],[\"C\",\"A\"]]");
        try {
            List<List<String>> paths = LeetCodeUtils.list(LeetCodeUtils.list("B", "C"), LeetCodeUtils.list("D", "B"), LeetCodeUtils.list("C", "A"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.destCity(paths)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"A\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "paths = [[\"A\",\"Z\"]]");
        try {
            List<List<String>> paths = LeetCodeUtils.list(LeetCodeUtils.list("A", "Z"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.destCity(paths)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Z\"");
        System.out.println();
    }
}

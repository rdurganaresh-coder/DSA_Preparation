import util.*;

class Solution0118_Pascal_s_Triangle {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> f = new ArrayList<>();
        f.add(List.of(1));
        for (int i = 0; i < numRows - 1; ++i) {
            List<Integer> g = new ArrayList<>();
            g.add(1);
            for (int j = 1; j < f.get(i).size(); ++j) {
                g.add(f.get(i).get(j - 1) + f.get(i).get(j));
            }
            g.add(1);
            f.add(g);
        }
        return f;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0118_Pascal_s_Triangle _tcSol = new Solution0118_Pascal_s_Triangle();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "numRows = 5");
        try {
            int numRows = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.generate(numRows)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "numRows = 1");
        try {
            int numRows = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.generate(numRows)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1]]");
        System.out.println();
    }
}
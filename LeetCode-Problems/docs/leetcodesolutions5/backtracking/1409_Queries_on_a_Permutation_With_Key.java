import util.*;

class Solution1409_Queries_on_a_Permutation_With_Key {
    public int[] processQueries(int[] queries, int m) {
        List<Integer> p = new LinkedList<>();
        for (int i = 1; i <= m; ++i) {
            p.add(i);
        }
        int[] ans = new int[queries.length];
        int i = 0;
        for (int v : queries) {
            int j = p.indexOf(v);
            ans[i++] = j;
            p.remove(j);
            p.add(0, v);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1409_Queries_on_a_Permutation_With_Key _tcSol = new Solution1409_Queries_on_a_Permutation_With_Key();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "queries = [3,1,2,1], m = 5");
        try {
            int[] queries = new int[]{3, 1, 2, 1};
            int m = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.processQueries(queries, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,1,2,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "queries = [4,1,2,2], m = 4");
        try {
            int[] queries = new int[]{4, 1, 2, 2};
            int m = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.processQueries(queries, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,1,2,0]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "queries = [7,5,5,8,3], m = 8");
        try {
            int[] queries = new int[]{7, 5, 5, 8, 3};
            int m = 8;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.processQueries(queries, m)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[6,5,0,7,5]");
        System.out.println();
    }
}
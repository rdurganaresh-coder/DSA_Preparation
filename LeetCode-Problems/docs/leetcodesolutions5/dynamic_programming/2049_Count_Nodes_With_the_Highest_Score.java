import util.*;

class Solution2049_Count_Nodes_With_the_Highest_Score {
    private List<Integer>[] g;
    private int ans;
    private long mx;
    private int n;

    public int countHighestScoreNodes(int[] parents) {
        n = parents.length;
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            g[parents[i]].add(i);
        }
        dfs(0, -1);
        return ans;
    }

    private int dfs(int i, int fa) {
        int cnt = 1;
        long score = 1;
        for (int j : g[i]) {
            if (j != fa) {
                int t = dfs(j, i);
                cnt += t;
                score *= t;
            }
        }
        if (n - cnt > 0) {
            score *= n - cnt;
        }
        if (mx < score) {
            mx = score;
            ans = 1;
        } else if (mx == score) {
            ++ans;
        }
        return cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2049_Count_Nodes_With_the_Highest_Score _tcSol = new Solution2049_Count_Nodes_With_the_Highest_Score();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "parents = [-1,2,0,2,0]");
        try {
            int[] parents = new int[]{-1, 2, 0, 2, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countHighestScoreNodes(parents)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "parents = [-1,2,0]");
        try {
            int[] parents = new int[]{-1, 2, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countHighestScoreNodes(parents)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}

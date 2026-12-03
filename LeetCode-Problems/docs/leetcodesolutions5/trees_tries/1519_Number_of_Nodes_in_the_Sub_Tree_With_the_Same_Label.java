import util.*;

class Solution1519_Number_of_Nodes_in_the_Sub_Tree_With_the_Same_Label {
    private List<Integer>[] g;
    private String labels;
    private int[] ans;
    private int[] cnt;

    public int[] countSubTrees(int n, int[][] edges, String labels) {
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        this.labels = labels;
        ans = new int[n];
        cnt = new int[26];
        dfs(0, -1);
        return ans;
    }

    private void dfs(int i, int fa) {
        int k = labels.charAt(i) - 'a';
        ans[i] -= cnt[k];
        cnt[k]++;
        for (int j : g[i]) {
            if (j != fa) {
                dfs(j, i);
            }
        }
        ans[i] += cnt[k];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1519_Number_of_Nodes_in_the_Sub_Tree_With_the_Same_Label _tcSol = new Solution1519_Number_of_Nodes_in_the_Sub_Tree_With_the_Same_Label();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], labels = \"abaedcd\"");
        try {
            int n = 7;
            int[][] edges = new int[][]{new int[]{0, 1}, new int[]{0, 2}, new int[]{1, 4}, new int[]{1, 5}, new int[]{2, 3}, new int[]{2, 6}};
            String labels = "abaedcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubTrees(n, edges, labels)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,1,1,1,1,1,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 4, edges = [[0,1],[1,2],[0,3]], labels = \"bbbb\"");
        try {
            int n = 4;
            int[][] edges = new int[][]{new int[]{0, 1}, new int[]{1, 2}, new int[]{0, 3}};
            String labels = "bbbb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubTrees(n, edges, labels)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,2,1,1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 5, edges = [[0,1],[0,2],[1,3],[0,4]], labels = \"aabab\"");
        try {
            int n = 5;
            int[][] edges = new int[][]{new int[]{0, 1}, new int[]{0, 2}, new int[]{1, 3}, new int[]{0, 4}};
            String labels = "aabab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubTrees(n, edges, labels)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,1,1,1]");
        System.out.println();
    }
}

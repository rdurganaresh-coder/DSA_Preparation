import util.*;

class Solution2791_Count_Paths_That_Can_Form_a_Palindrome_in_a_Tree {
    private List<int[]>[] g;
    private Map<Integer, Integer> cnt = new HashMap<>();
    private long ans;

    public long countPalindromePaths(List<Integer> parent, String s) {
        int n = parent.size();
        g = new List[n];
        cnt.put(0, 1);
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            int p = parent.get(i);
            g[p].add(new int[] {i, 1 << (s.charAt(i) - 'a')});
        }
        dfs(0, 0);
        return ans;
    }

    private void dfs(int i, int xor) {
        for (int[] e : g[i]) {
            int j = e[0], v = e[1];
            int x = xor ^ v;
            ans += cnt.getOrDefault(x, 0);
            for (int k = 0; k < 26; ++k) {
                ans += cnt.getOrDefault(x ^ (1 << k), 0);
            }
            cnt.merge(x, 1, Integer::sum);
            dfs(j, x);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2791_Count_Paths_That_Can_Form_a_Palindrome_in_a_Tree _tcSol = new Solution2791_Count_Paths_That_Can_Form_a_Palindrome_in_a_Tree();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "parent = [-1,0,0,1,1,2], s = \"acaabc\"");
        try {
            List<Integer> parent = LeetCodeUtils.list(-1, 0, 0, 1, 1, 2);
            String s = "acaabc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPalindromePaths(parent, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "parent = [-1,0,0,0,0], s = \"aaaaa\"");
        try {
            List<Integer> parent = LeetCodeUtils.list(-1, 0, 0, 0, 0);
            String s = "aaaaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPalindromePaths(parent, s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}

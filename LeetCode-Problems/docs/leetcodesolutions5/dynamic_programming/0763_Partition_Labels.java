import util.*;

class Solution0763_Partition_Labels {
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> ans = new ArrayList<>();
        int mx = 0, j = 0;
        for (int i = 0; i < n; ++i) {
            mx = Math.max(mx, last[s.charAt(i) - 'a']);
            if (mx == i) {
                ans.add(i - j + 1);
                j = i + 1;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0763_Partition_Labels _tcSol = new Solution0763_Partition_Labels();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"ababcbacadefegdehijhklij\"");
        try {
            String s = "ababcbacadefegdehijhklij";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.partitionLabels(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[9,7,8]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"eccbbbbdec\"");
        try {
            String s = "eccbbbbdec";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.partitionLabels(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[10]");
        System.out.println();
    }
}
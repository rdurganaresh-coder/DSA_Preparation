import util.*;

class Solution1781_Sum_of_Beauty_of_All_Substrings_2 {
    public int beautySum(String s) {
        int n = s.length();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int[] cnt = new int[26];
            Map<Integer, Integer> freq = new HashMap<>();
            int mi = 1, mx = 1;
            for (int j = i; j < n; ++j) {
                int k = s.charAt(j) - 'a';
                freq.merge(cnt[k], -1, Integer::sum);
                ++cnt[k];
                freq.merge(cnt[k], 1, Integer::sum);

                if (cnt[k] == 1) {
                    mi = 1;
                }
                if (freq.getOrDefault(mi, 0) == 0) {
                    ++mi;
                }
                if (cnt[k] > mx) {
                    mx = cnt[k];
                }
                ans += mx - mi;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1781_Sum_of_Beauty_of_All_Substrings_2 _tcSol = new Solution1781_Sum_of_Beauty_of_All_Substrings_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aabcb\"");
        try {
            String s = "aabcb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.beautySum(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aabcbaa\"");
        try {
            String s = "aabcbaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.beautySum(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "17");
        System.out.println();
    }
}
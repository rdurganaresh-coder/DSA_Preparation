import util.*;

class Solution3329_Count_Substrings_With_K_Frequency_Characters_II {
    public long numberOfSubstrings(String s, int k) {
        int[] cnt = new int[26];
        long ans = 0;
        for (int l = 0, r = 0; r < s.length(); ++r) {
            int c = s.charAt(r) - 'a';
            ++cnt[c];
            while (cnt[c] >= k) {
                --cnt[s.charAt(l) - 'a'];
                l++;
            }
            ans += l;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3329_Count_Substrings_With_K_Frequency_Characters_II _tcSol = new Solution3329_Count_Substrings_With_K_Frequency_Characters_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abacb\", k = 2");
        try {
            String s = "abacb";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSubstrings(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcde\", k = 1");
        try {
            String s = "abcde";
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfSubstrings(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();
    }
}

import util.*;

class Solution3016_Minimum_Number_of_Pushes_to_Type_Word_II {
    public int minimumPushes(String word) {
        int[] cnt = new int[26];
        for (int i = 0; i < word.length(); ++i) {
            ++cnt[word.charAt(i) - 'a'];
        }
        Arrays.sort(cnt);
        int ans = 0;
        for (int i = 0; i < 26; ++i) {
            ans += (i / 8 + 1) * cnt[26 - i - 1];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3016_Minimum_Number_of_Pushes_to_Type_Word_II _tcSol = new Solution3016_Minimum_Number_of_Pushes_to_Type_Word_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "word = \"abcde\"");
        try {
            String word = "abcde";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPushes(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "word = \"xyzxyzxyzxyz\"");
        try {
            String word = "xyzxyzxyzxyz";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPushes(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "word = \"aabbccddeeffgghhiiiiii\"");
        try {
            String word = "aabbccddeeffgghhiiiiii";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPushes(word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "24");
        System.out.println();
    }
}
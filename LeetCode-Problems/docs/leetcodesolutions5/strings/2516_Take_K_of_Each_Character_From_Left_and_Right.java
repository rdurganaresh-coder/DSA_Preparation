import util.*;

class Solution2516_Take_K_of_Each_Character_From_Left_and_Right {
    public int takeCharacters(String s, int k) {
        int[] cnt = new int[3];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        for (int x : cnt) {
            if (x < k) {
                return -1;
            }
        }
        int mx = 0, j = 0;
        for (int i = 0; i < n; ++i) {
            int c = s.charAt(i) - 'a';
            --cnt[c];
            while (cnt[c] < k) {
                ++cnt[s.charAt(j++) - 'a'];
            }
            mx = Math.max(mx, i - j + 1);
        }
        return n - mx;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2516_Take_K_of_Each_Character_From_Left_and_Right _tcSol = new Solution2516_Take_K_of_Each_Character_From_Left_and_Right();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aabaaaacaabc\", k = 2");
        try {
            String s = "aabaaaacaabc";
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.takeCharacters(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"a\", k = 1");
        try {
            String s = "a";
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.takeCharacters(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
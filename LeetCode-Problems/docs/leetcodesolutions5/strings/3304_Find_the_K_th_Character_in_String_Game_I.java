import util.*;

class Solution3304_Find_the_K_th_Character_in_String_Game_I {
    public char kthCharacter(int k) {
        List<Integer> word = new ArrayList<>();
        word.add(0);
        while (word.size() < k) {
            for (int i = 0, m = word.size(); i < m; ++i) {
                word.add((word.get(i) + 1) % 26);
            }
        }
        return (char) ('a' + word.get(k - 1));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3304_Find_the_K_th_Character_in_String_Game_I _tcSol = new Solution3304_Find_the_K_th_Character_in_String_Game_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "k = 5");
        try {
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthCharacter(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"b\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "k = 10");
        try {
            int k = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kthCharacter(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"c\"");
        System.out.println();
    }
}

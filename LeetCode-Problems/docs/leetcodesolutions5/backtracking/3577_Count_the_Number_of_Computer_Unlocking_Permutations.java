import util.*;

class Solution3577_Count_the_Number_of_Computer_Unlocking_Permutations {
    public int countPermutations(int[] complexity) {
        final int mod = (int) 1e9 + 7;
        long ans = 1;
        for (int i = 1; i < complexity.length; ++i) {
            if (complexity[i] <= complexity[0]) {
                return 0;
            }
            ans = ans * i % mod;
        }
        return (int) ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3577_Count_the_Number_of_Computer_Unlocking_Permutations _tcSol = new Solution3577_Count_the_Number_of_Computer_Unlocking_Permutations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "complexity = [1,2,3]");
        try {
            int[] complexity = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPermutations(complexity)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "complexity = [3,3,3,4,4,4]");
        try {
            int[] complexity = new int[]{3, 3, 3, 4, 4, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPermutations(complexity)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
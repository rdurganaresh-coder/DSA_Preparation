import util.*;

class Solution2405_Optimal_Partition_of_String {
    public int partitionString(String s) {
        int ans = 1, mask = 0;
        for (int i = 0; i < s.length(); ++i) {
            int x = s.charAt(i) - 'a';
            if ((mask >> x & 1) == 1) {
                ++ans;
                mask = 0;
            }
            mask |= 1 << x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2405_Optimal_Partition_of_String _tcSol = new Solution2405_Optimal_Partition_of_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abacaba\"");
        try {
            String s = "abacaba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.partitionString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"ssssss\"");
        try {
            String s = "ssssss";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.partitionString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}

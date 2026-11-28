package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2086_Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters {
    public int minimumBuckets(String street) {
        int n = street.length();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (street.charAt(i) == 'H') {
                if (i + 1 < n && street.charAt(i + 1) == '.') {
                    ++ans;
                    i += 2;
                } else if (i > 0 && street.charAt(i - 1) == '.') {
                    ++ans;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2086_Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters _tcSol = new Solution2086_Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "hamsters = \"H..H\"");
        try {
            String street = "H..H";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumBuckets(street)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "hamsters = \".H.H.\"");
        try {
            String street = ".H.H.";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumBuckets(street)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "hamsters = \".HHH.\"");
        try {
            String street = ".HHH.";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumBuckets(street)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
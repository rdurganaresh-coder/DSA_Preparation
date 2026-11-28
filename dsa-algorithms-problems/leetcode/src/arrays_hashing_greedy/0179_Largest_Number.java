package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0179_Largest_Number {
    public String largestNumber(int[] nums) {
        List<String> vs = new ArrayList<>();
        for (int v : nums) {
            vs.add(v + "");
        }
        vs.sort((a, b) -> (b + a).compareTo(a + b));
        if ("0".equals(vs.get(0))) {
            return "0";
        }
        return String.join("", vs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0179_Largest_Number _tcSol = new Solution0179_Largest_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [10,2]");
        try {
            int[] nums = new int[]{10, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"210\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,30,34,5,9]");
        try {
            int[] nums = new int[]{3, 30, 34, 5, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"9534330\"");
        System.out.println();
    }
}
package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution1773_Count_Items_Matching_a_Rule {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int i = ruleKey.charAt(0) == 't' ? 0 : (ruleKey.charAt(0) == 'c' ? 1 : 2);
        int ans = 0;
        for (var v : items) {
            if (v.get(i).equals(ruleValue)) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1773_Count_Items_Matching_a_Rule _tcSol = new Solution1773_Count_Items_Matching_a_Rule();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "items = [[\"phone\",\"blue\",\"pixel\"],[\"computer\",\"silver\",\"lenovo\"],[\"phone\",\"gold\",\"iphone\"]], ruleKey = \"color\", ruleValue = \"silver\"");
        try {
            List<List<String>> items = LeetCodeUtils.list(LeetCodeUtils.list("phone", "blue", "pixel"), LeetCodeUtils.list("computer", "silver", "lenovo"), LeetCodeUtils.list("phone", "gold", "iphone"));
            String ruleKey = "color";
            String ruleValue = "silver";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countMatches(items, ruleKey, ruleValue)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "items = [[\"phone\",\"blue\",\"pixel\"],[\"computer\",\"silver\",\"phone\"],[\"phone\",\"gold\",\"iphone\"]], ruleKey = \"type\", ruleValue = \"phone\"");
        try {
            List<List<String>> items = LeetCodeUtils.list(LeetCodeUtils.list("phone", "blue", "pixel"), LeetCodeUtils.list("computer", "silver", "phone"), LeetCodeUtils.list("phone", "gold", "iphone"));
            String ruleKey = "type";
            String ruleValue = "phone";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countMatches(items, ruleKey, ruleValue)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}
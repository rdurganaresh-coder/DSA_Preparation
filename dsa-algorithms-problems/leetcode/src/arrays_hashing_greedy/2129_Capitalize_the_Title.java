package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2129_Capitalize_the_Title {
    public String capitalizeTitle(String title) {
        List<String> ans = new ArrayList<>();
        for (String s : title.split(" ")) {
            if (s.length() < 3) {
                ans.add(s.toLowerCase());
            } else {
                ans.add(s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase());
            }
        }
        return String.join(" ", ans);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2129_Capitalize_the_Title _tcSol = new Solution2129_Capitalize_the_Title();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "title = \"capiTalIze tHe titLe\"");
        try {
            String title = "capiTalIze tHe titLe";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.capitalizeTitle(title)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Capitalize The Title\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "title = \"First leTTeR of EACH Word\"");
        try {
            String title = "First leTTeR of EACH Word";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.capitalizeTitle(title)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"First Letter of Each Word\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "title = \"i lOve leetcode\"");
        try {
            String title = "i lOve leetcode";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.capitalizeTitle(title)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"i Love Leetcode\"");
        System.out.println();
    }
}
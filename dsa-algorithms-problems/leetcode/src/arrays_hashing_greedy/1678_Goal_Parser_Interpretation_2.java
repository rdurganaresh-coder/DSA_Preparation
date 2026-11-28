package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1678_Goal_Parser_Interpretation_2 {
    public String interpret(String command) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < command.length(); ++i) {
            char c = command.charAt(i);
            if (c == 'G') {
                ans.append(c);
            } else if (c == '(') {
                ans.append(command.charAt(i + 1) == ')' ? "o" : "al");
            }
        }
        return ans.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1678_Goal_Parser_Interpretation_2 _tcSol = new Solution1678_Goal_Parser_Interpretation_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "command = \"G()(al)\"");
        try {
            String command = "G()(al)";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.interpret(command)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Goal\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "command = \"G()()()()(al)\"");
        try {
            String command = "G()()()()(al)";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.interpret(command)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Gooooal\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "command = \"(al)G(al)()()G\"");
        try {
            String command = "(al)G(al)()()G";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.interpret(command)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"alGalooG\"");
        System.out.println();
    }
}
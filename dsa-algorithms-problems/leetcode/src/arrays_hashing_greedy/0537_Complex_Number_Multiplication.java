package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0537_Complex_Number_Multiplication {
    public String complexNumberMultiply(String num1, String num2) {
        int[] x = parse(num1);
        int[] y = parse(num2);
        int a1 = x[0], b1 = x[1], a2 = y[0], b2 = y[1];
        return (a1 * a2 - b1 * b2) + "+" + (a1 * b2 + a2 * b1) + "i";
    }

    private int[] parse(String s) {
        var cs = s.substring(0, s.length() - 1).split("\\+");
        return new int[] {Integer.parseInt(cs[0]), Integer.parseInt(cs[1])};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0537_Complex_Number_Multiplication _tcSol = new Solution0537_Complex_Number_Multiplication();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num1 = \"1+1i\", num2 = \"1+1i\"");
        try {
            String num1 = "1+1i";
            String num2 = "1+1i";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.complexNumberMultiply(num1, num2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"0+2i\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num1 = \"1+-1i\", num2 = \"1+-1i\"");
        try {
            String num1 = "1+-1i";
            String num2 = "1+-1i";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.complexNumberMultiply(num1, num2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"0+-2i\"");
        System.out.println();
    }
}
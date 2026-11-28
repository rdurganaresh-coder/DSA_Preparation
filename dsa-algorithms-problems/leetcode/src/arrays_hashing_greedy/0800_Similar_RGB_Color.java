package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0800_Similar_RGB_Color {
    public String similarRGB(String color) {
        String a = color.substring(1, 3), b = color.substring(3, 5), c = color.substring(5, 7);
        return "#" + f(a) + f(b) + f(c);
    }

    private String f(String x) {
        int q = Integer.parseInt(x, 16);
        q = q / 17 + (q % 17 > 8 ? 1 : 0);
        return String.format("%02x", 17 * q);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0800_Similar_RGB_Color _tcSol = new Solution0800_Similar_RGB_Color();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "color = \"#09f166\"");
        try {
            String color = "#09f166";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.similarRGB(color)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"#11ee66\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "color = \"#4e3fe1\"");
        try {
            String color = "#4e3fe1";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.similarRGB(color)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"#5544dd\"");
        System.out.println();
    }
}
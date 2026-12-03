import util.*;

class Solution1404_Number_of_Steps_to_Reduce_a_Number_in_Binary_Representation_to_One {
    public int numSteps(String s) {
        boolean carry = false;
        int ans = 0;
        for (int i = s.length() - 1; i > 0; --i) {
            char c = s.charAt(i);
            if (carry) {
                if (c == '0') {
                    c = '1';
                    carry = false;
                } else {
                    c = '0';
                }
            }
            if (c == '1') {
                ++ans;
                carry = true;
            }
            ++ans;
        }
        if (carry) {
            ++ans;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1404_Number_of_Steps_to_Reduce_a_Number_in_Binary_Representation_to_One _tcSol = new Solution1404_Number_of_Steps_to_Reduce_a_Number_in_Binary_Representation_to_One();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1101\"");
        try {
            String s = "1101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSteps(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"10\"");
        try {
            String s = "10";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSteps(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"1\"");
        try {
            String s = "1";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numSteps(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
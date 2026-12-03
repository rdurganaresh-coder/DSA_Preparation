import util.*;

class Solution1784_Check_if_Binary_String_Has_at_Most_One_Segment_of_Ones {
    public boolean checkOnesSegment(String s) {
        return !s.contains("01");
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1784_Check_if_Binary_String_Has_at_Most_One_Segment_of_Ones _tcSol = new Solution1784_Check_if_Binary_String_Has_at_Most_One_Segment_of_Ones();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"1001\"");
        try {
            String s = "1001";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkOnesSegment(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"110\"");
        try {
            String s = "110";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkOnesSegment(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}
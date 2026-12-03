import util.*;

class Solution0551_Student_Attendance_Record_I {
    public boolean checkRecord(String s) {
        return s.indexOf("A") == s.lastIndexOf("A") && !s.contains("LLL");
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0551_Student_Attendance_Record_I _tcSol = new Solution0551_Student_Attendance_Record_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"PPALLP\"");
        try {
            String s = "PPALLP";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkRecord(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"PPALLL\"");
        try {
            String s = "PPALLL";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkRecord(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
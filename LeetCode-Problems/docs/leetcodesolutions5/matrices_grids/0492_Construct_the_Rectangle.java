import util.*;

class Solution0492_Construct_the_Rectangle {
    public int[] constructRectangle(int area) {
        int w = (int) Math.sqrt(area);
        while (area % w != 0) {
            --w;
        }
        return new int[] {area / w, w};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0492_Construct_the_Rectangle _tcSol = new Solution0492_Construct_the_Rectangle();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "area = 4");
        try {
            int area = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.constructRectangle(area)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "area = 37");
        try {
            int area = 37;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.constructRectangle(area)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[37,1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "area = 122122");
        try {
            int area = 122122;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.constructRectangle(area)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[427,286]");
        System.out.println();
    }
}
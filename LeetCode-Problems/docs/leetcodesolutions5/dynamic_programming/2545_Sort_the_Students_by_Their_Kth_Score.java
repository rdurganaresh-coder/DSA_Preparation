import util.*;

class Solution2545_Sort_the_Students_by_Their_Kth_Score {
    public int[][] sortTheStudents(int[][] score, int k) {
        Arrays.sort(score, (a, b) -> b[k] - a[k]);
        return score;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2545_Sort_the_Students_by_Their_Kth_Score _tcSol = new Solution2545_Sort_the_Students_by_Their_Kth_Score();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "score = [[10,6,9,1],[7,5,11,2],[4,8,3,15]], k = 2");
        try {
            int[][] score = new int[][]{new int[]{10, 6, 9, 1}, new int[]{7, 5, 11, 2}, new int[]{4, 8, 3, 15}};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortTheStudents(score, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[7,5,11,2],[10,6,9,1],[4,8,3,15]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "score = [[3,4],[5,6]], k = 0");
        try {
            int[][] score = new int[][]{new int[]{3, 4}, new int[]{5, 6}};
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortTheStudents(score, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[5,6],[3,4]]");
        System.out.println();
    }
}
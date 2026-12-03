import util.*;

class Solution3281_Maximize_Score_of_Numbers_in_Ranges {
    private int[] start;
    private int d;

    public int maxPossibleScore(int[] start, int d) {
        Arrays.sort(start);
        this.start = start;
        this.d = d;
        int n = start.length;
        int l = 0, r = start[n - 1] + d - start[0];
        while (l < r) {
            int mid = (l + r + 1) >>> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private boolean check(int mi) {
        long last = Long.MIN_VALUE;
        for (int st : start) {
            if (last + mi > st + d) {
                return false;
            }
            last = Math.max(st, last + mi);
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3281_Maximize_Score_of_Numbers_in_Ranges _tcSol = new Solution3281_Maximize_Score_of_Numbers_in_Ranges();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "start = [6,0,3], d = 2");
        try {
            int[] start = new int[]{6, 0, 3};
            int d = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxPossibleScore(start, d)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "start = [2,6,13,13], d = 5");
        try {
            int[] start = new int[]{2, 6, 13, 13};
            int d = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxPossibleScore(start, d)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}

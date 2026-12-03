/* The knows API is defined in the parent class Relation.
import util.*;

      boolean knows(int a, int b); */

class Solution0277_Find_the_Celebrity extends Relation {
    public int findCelebrity(int n) {
        int ans = 0;
        for (int i = 1; i < n; ++i) {
            if (knows(ans, i)) {
                ans = i;
            }
        }
        for (int i = 0; i < n; ++i) {
            if (ans != i) {
                if (knows(ans, i) || !knows(i, ans)) {
                    return -1;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int findCelebrity(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0277_Find_the_Celebrity (unsupported types (int findCelebrity(...)))");
        try {
            Solution0277_Find_the_Celebrity _tcSol = new Solution0277_Find_the_Celebrity();
            Object _res = _tcSol.findCelebrity(0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
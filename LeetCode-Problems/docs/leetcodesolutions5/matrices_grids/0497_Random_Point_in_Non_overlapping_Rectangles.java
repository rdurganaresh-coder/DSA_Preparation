import util.*;

class Solution0497_Random_Point_in_Non_overlapping_Rectangles {
    private int[] s;
    private int[][] rects;
    private Random random = new Random();

    public Solution0497_Random_Point_in_Non_overlapping_Rectangles(int[][] rects) {
        int n = rects.length;
        s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
        }
        this.rects = rects;
    }

    public int[] pick() {
        int n = rects.length;
        int v = 1 + random.nextInt(s[n]);
        int left = 0, right = n;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (s[mid] >= v) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        int[] rect = rects[left - 1];
        return new int[] {rect[0] + random.nextInt(rect[2] - rect[0] + 1),
            rect[1] + random.nextInt(rect[3] - rect[1] + 1)};
    }

    // ===== Generated test cases (fallback runner: unsupported types (int[] pick(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0497_Random_Point_in_Non_overlapping_Rectangles (unsupported types (int[] pick(...)))");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}

/**
 * Your Solution0497_Random_Point_in_Non_overlapping_Rectangles object will be instantiated and called as such:
 * Solution0497_Random_Point_in_Non_overlapping_Rectangles obj = new Solution0497_Random_Point_in_Non_overlapping_Rectangles(rects);
 * int[] param_1 = obj.pick();
 */
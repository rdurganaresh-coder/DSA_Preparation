import util.*;

class Solution0119_Pascal_s_Triangle_II {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> f = new ArrayList<>();
        for (int i = 0; i < rowIndex + 1; ++i) {
            f.add(1);
        }
        for (int i = 2; i < rowIndex + 1; ++i) {
            for (int j = i - 1; j > 0; --j) {
                f.set(j, f.get(j) + f.get(j - 1));
            }
        }
        return f;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0119_Pascal_s_Triangle_II _tcSol = new Solution0119_Pascal_s_Triangle_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "rowIndex = 3");
        try {
            int rowIndex = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getRow(rowIndex)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,3,3,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "rowIndex = 0");
        try {
            int rowIndex = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getRow(rowIndex)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "rowIndex = 1");
        try {
            int rowIndex = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getRow(rowIndex)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1]");
        System.out.println();
    }
}
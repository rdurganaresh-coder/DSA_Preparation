import util.*;

class Solution1496_Path_Crossing {
    public boolean isPathCrossing(String path) {
        int i = 0, j = 0;
        Set<Integer> vis = new HashSet<>();
        vis.add(0);
        for (int k = 0, n = path.length(); k < n; ++k) {
            switch (path.charAt(k)) {
                case 'N' -> --i;
                case 'S' -> ++i;
                case 'E' -> ++j;
                case 'W' -> --j;
            }
            int t = i * 20000 + j;
            if (!vis.add(t)) {
                return true;
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1496_Path_Crossing _tcSol = new Solution1496_Path_Crossing();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "path = \"NES\"");
        try {
            String path = "NES";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPathCrossing(path)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "path = \"NESWW\"");
        try {
            String path = "NESWW";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPathCrossing(path)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}
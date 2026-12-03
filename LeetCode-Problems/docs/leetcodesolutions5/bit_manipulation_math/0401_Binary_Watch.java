import util.*;

class Solution0401_Binary_Watch {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < 12; ++i) {
            for (int j = 0; j < 60; ++j) {
                if (Integer.bitCount(i) + Integer.bitCount(j) == turnedOn) {
                    ans.add(String.format("%d:%02d", i, j));
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0401_Binary_Watch _tcSol = new Solution0401_Binary_Watch();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "turnedOn = 1");
        try {
            int turnedOn = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.readBinaryWatch(turnedOn)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"0:01\",\"0:02\",\"0:04\",\"0:08\",\"0:16\",\"0:32\",\"1:00\",\"2:00\",\"4:00\",\"8:00\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "turnedOn = 9");
        try {
            int turnedOn = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.readBinaryWatch(turnedOn)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[]");
        System.out.println();
    }
}
import util.*;

class Solution1441_Build_an_Array_With_Stack_Operations {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans = new ArrayList<>();
        int cur = 1;
        for (int x : target) {
            while (cur < x) {
                ans.addAll(List.of("Push", "Pop"));
                ++cur;
            }
            ans.add("Push");
            ++cur;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1441_Build_an_Array_With_Stack_Operations _tcSol = new Solution1441_Build_an_Array_With_Stack_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "target = [1,3], n = 3");
        try {
            int[] target = new int[]{1, 3};
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.buildArray(target, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"Push\",\"Push\",\"Pop\",\"Push\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "target = [1,2,3], n = 3");
        try {
            int[] target = new int[]{1, 2, 3};
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.buildArray(target, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"Push\",\"Push\",\"Push\"]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "target = [1,2], n = 4");
        try {
            int[] target = new int[]{1, 2};
            int n = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.buildArray(target, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"Push\",\"Push\"]");
        System.out.println();
    }
}

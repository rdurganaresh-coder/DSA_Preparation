import util.*;

class Solution0658_Find_K_Closest_Elements {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = Arrays.stream(arr)
                                .boxed()
                                .sorted((a, b) -> {
                                    int v = Math.abs(a - x) - Math.abs(b - x);
                                    return v == 0 ? a - b : v;
                                })
                                .collect(Collectors.toList());
        ans = ans.subList(0, k);
        Collections.sort(ans);
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0658_Find_K_Closest_Elements _tcSol = new Solution0658_Find_K_Closest_Elements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [1,2,3,4,5], k = 4, x = 3");
        try {
            int[] arr = new int[]{1, 2, 3, 4, 5};
            int k = 4;
            int x = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findClosestElements(arr, k, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [1,1,2,3,4,5], k = 4, x = -1");
        try {
            int[] arr = new int[]{1, 1, 2, 3, 4, 5};
            int k = 4;
            int x = -1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findClosestElements(arr, k, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,2,3]");
        System.out.println();
    }
}
import util.*;

class Solution2584_Split_the_Array_to_Make_Coprime_Products {
    public int findValidSplit(int[] nums) {
        Map<Integer, Integer> first = new HashMap<>();
        int n = nums.length;
        int[] last = new int[n];
        for (int i = 0; i < n; ++i) {
            last[i] = i;
        }
        for (int i = 0; i < n; ++i) {
            int x = nums[i];
            for (int j = 2; j <= x / j; ++j) {
                if (x % j == 0) {
                    if (first.containsKey(j)) {
                        last[first.get(j)] = i;
                    } else {
                        first.put(j, i);
                    }
                    while (x % j == 0) {
                        x /= j;
                    }
                }
            }
            if (x > 1) {
                if (first.containsKey(x)) {
                    last[first.get(x)] = i;
                } else {
                    first.put(x, i);
                }
            }
        }
        int mx = last[0];
        for (int i = 0; i < n; ++i) {
            if (mx < i) {
                return mx;
            }
            mx = Math.max(mx, last[i]);
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2584_Split_the_Array_to_Make_Coprime_Products _tcSol = new Solution2584_Split_the_Array_to_Make_Coprime_Products();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,7,8,15,3,5]");
        try {
            int[] nums = new int[]{4, 7, 8, 15, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findValidSplit(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,7,15,8,3,5]");
        try {
            int[] nums = new int[]{4, 7, 15, 8, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findValidSplit(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
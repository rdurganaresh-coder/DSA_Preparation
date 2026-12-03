import util.*;

class Solution1452_People_Whose_List_of_Favorite_Companies_Is_Not_a_Subset_of_Another_List {
    public List<Integer> peopleIndexes(List<List<String>> favoriteCompanies) {
        int n = favoriteCompanies.size();
        Map<String, Integer> d = new HashMap<>();
        int idx = 0;
        Set<Integer>[] nums = new Set[n];
        Arrays.setAll(nums, i -> new HashSet<>());
        for (int i = 0; i < n; ++i) {
            var ss = favoriteCompanies.get(i);
            for (var s : ss) {
                if (!d.containsKey(s)) {
                    d.put(s, idx++);
                }
                nums[i].add(d.get(s));
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            boolean ok = true;
            for (int j = 0; j < n && ok; ++j) {
                if (i != j && nums[j].containsAll(nums[i])) {
                    ok = false;
                }
            }
            if (ok) {
                ans.add(i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1452_People_Whose_List_of_Favorite_Companies_Is_Not_a_Subset_of_Another_List _tcSol = new Solution1452_People_Whose_List_of_Favorite_Companies_Is_Not_a_Subset_of_Another_List();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "favoriteCompanies = [[\"leetcode\",\"google\",\"facebook\"],[\"google\",\"microsoft\"],[\"google\",\"facebook\"],[\"google\"],[\"amazon\"]]");
        try {
            List<List<String>> favoriteCompanies = LeetCodeUtils.list(LeetCodeUtils.list("leetcode", "google", "facebook"), LeetCodeUtils.list("google", "microsoft"), LeetCodeUtils.list("google", "facebook"), LeetCodeUtils.list("google"), LeetCodeUtils.list("amazon"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.peopleIndexes(favoriteCompanies)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "favoriteCompanies = [[\"leetcode\",\"google\",\"facebook\"],[\"leetcode\",\"amazon\"],[\"facebook\",\"google\"]]");
        try {
            List<List<String>> favoriteCompanies = LeetCodeUtils.list(LeetCodeUtils.list("leetcode", "google", "facebook"), LeetCodeUtils.list("leetcode", "amazon"), LeetCodeUtils.list("facebook", "google"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.peopleIndexes(favoriteCompanies)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "favoriteCompanies = [[\"leetcode\"],[\"google\"],[\"facebook\"],[\"amazon\"]]");
        try {
            List<List<String>> favoriteCompanies = LeetCodeUtils.list(LeetCodeUtils.list("leetcode"), LeetCodeUtils.list("google"), LeetCodeUtils.list("facebook"), LeetCodeUtils.list("amazon"));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.peopleIndexes(favoriteCompanies)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,2,3]");
        System.out.println();
    }
}

import util.*;

class Solution0207_Course_Schedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] g = new List[numCourses];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] indeg = new int[numCourses];
        for (var p : prerequisites) {
            int a = p[0], b = p[1];
            g[b].add(a);
            ++indeg[a];
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; ++i) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        while (!q.isEmpty()) {
            int i = q.poll();
            --numCourses;
            for (int j : g[i]) {
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
            }
        }
        return numCourses == 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0207_Course_Schedule _tcSol = new Solution0207_Course_Schedule();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "numCourses = 2, prerequisites = [[1,0]]");
        try {
            int numCourses = 2;
            int[][] prerequisites = new int[][]{new int[]{1, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canFinish(numCourses, prerequisites)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "numCourses = 2, prerequisites = [[1,0],[0,1]]");
        try {
            int numCourses = 2;
            int[][] prerequisites = new int[][]{new int[]{1, 0}, new int[]{0, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canFinish(numCourses, prerequisites)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}

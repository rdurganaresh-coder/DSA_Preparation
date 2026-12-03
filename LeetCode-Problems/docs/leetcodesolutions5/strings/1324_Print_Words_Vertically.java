import util.*;

class Solution1324_Print_Words_Vertically {
    public List<String> printVertically(String s) {
        String[] words = s.split(" ");
        int n = 0;
        for (var w : words) {
            n = Math.max(n, w.length());
        }
        List<String> ans = new ArrayList<>();
        for (int j = 0; j < n; ++j) {
            StringBuilder t = new StringBuilder();
            for (var w : words) {
                t.append(j < w.length() ? w.charAt(j) : ' ');
            }
            while (t.length() > 0 && t.charAt(t.length() - 1) == ' ') {
                t.deleteCharAt(t.length() - 1);
            }
            ans.add(t.toString());
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1324_Print_Words_Vertically _tcSol = new Solution1324_Print_Words_Vertically();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"HOW ARE YOU\"");
        try {
            String s = "HOW ARE YOU";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.printVertically(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"HAY\",\"ORO\",\"WEU\"]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"TO BE OR NOT TO BE\"");
        try {
            String s = "TO BE OR NOT TO BE";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.printVertically(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"TBONTB\",\"OEROOE\",\" T\"]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"CONTEST IS COMING\"");
        try {
            String s = "CONTEST IS COMING";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.printVertically(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[\"CIC\",\"OSO\",\"N M\",\"T I\",\"E N\",\"S G\",\"T\"]");
        System.out.println();
    }
}
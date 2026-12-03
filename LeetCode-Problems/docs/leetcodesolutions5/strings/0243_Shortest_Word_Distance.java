import util.*;

class Solution0243_Shortest_Word_Distance {
    public int shortestDistance(String[] wordsDict, String word1, String word2) {
        int ans = 0x3f3f3f3f;
        for (int k = 0, i = -1, j = -1; k < wordsDict.length; ++k) {
            if (wordsDict[k].equals(word1)) {
                i = k;
            }
            if (wordsDict[k].equals(word2)) {
                j = k;
            }
            if (i != -1 && j != -1) {
                ans = Math.min(ans, Math.abs(i - j));
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0243_Shortest_Word_Distance _tcSol = new Solution0243_Shortest_Word_Distance();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "wordsDict = [\"practice\", \"makes\", \"perfect\", \"coding\", \"makes\"], word1 = \"coding\", word2 = \"practice\"");
        try {
            String[] wordsDict = new String[]{"practice", "makes", "perfect", "coding", "makes"};
            String word1 = "coding";
            String word2 = "practice";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shortestDistance(wordsDict, word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "wordsDict = [\"practice\", \"makes\", \"perfect\", \"coding\", \"makes\"], word1 = \"makes\", word2 = \"coding\"");
        try {
            String[] wordsDict = new String[]{"practice", "makes", "perfect", "coding", "makes"};
            String word1 = "makes";
            String word2 = "coding";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shortestDistance(wordsDict, word1, word2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
import util.*;

class Solution0127_Word_Ladder {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        int ans = 1;
        while (!q.isEmpty()) {
            ++ans;
            for (int i = q.size(); i > 0; --i) {
                String s = q.poll();
                char[] chars = s.toCharArray();
                for (int j = 0; j < chars.length; ++j) {
                    char ch = chars[j];
                    for (char k = 'a'; k <= 'z'; ++k) {
                        chars[j] = k;
                        String t = new String(chars);
                        if (!words.contains(t)) {
                            continue;
                        }
                        if (endWord.equals(t)) {
                            return ans;
                        }
                        q.offer(t);
                        words.remove(t);
                    }
                    chars[j] = ch;
                }
            }
        }
        return 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0127_Word_Ladder _tcSol = new Solution0127_Word_Ladder();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "beginWord = \"hit\", endWord = \"cog\", wordList = [\"hot\",\"dot\",\"dog\",\"lot\",\"log\",\"cog\"]");
        try {
            String beginWord = "hit";
            String endWord = "cog";
            List<String> wordList = LeetCodeUtils.list("hot", "dot", "dog", "lot", "log", "cog");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.ladderLength(beginWord, endWord, wordList)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "beginWord = \"hit\", endWord = \"cog\", wordList = [\"hot\",\"dot\",\"dog\",\"lot\",\"log\"]");
        try {
            String beginWord = "hit";
            String endWord = "cog";
            List<String> wordList = LeetCodeUtils.list("hot", "dot", "dog", "lot", "log");
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.ladderLength(beginWord, endWord, wordList)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
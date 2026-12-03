/**
 * // This is the FontInfo's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface FontInfo {
 *     // Return the width of char ch when fontSize is used.
 *     public int getWidth(int fontSize, char ch) {}
 *     // Return Height of any char when fontSize is used.
 *     public int getHeight(int fontSize)
 * }
 */
import util.*;

class Solution1618_Maximum_Font_to_Fit_a_Sentence_in_a_Screen {
    public int maxFont(String text, int w, int h, int[] fonts, FontInfo fontInfo) {
        int left = 0, right = fonts.length - 1;
        while (left < right) {
            int mid = (left + right + 1) >> 1;
            if (check(text, fonts[mid], w, h, fontInfo)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return check(text, fonts[left], w, h, fontInfo) ? fonts[left] : -1;
    }

    private boolean check(String text, int size, int w, int h, FontInfo fontInfo) {
        if (fontInfo.getHeight(size) > h) {
            return false;
        }
        int width = 0;
        for (char c : text.toCharArray()) {
            width += fontInfo.getWidth(size, c);
        }
        return width <= w;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int maxFont(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1618_Maximum_Font_to_Fit_a_Sentence_in_a_Screen (unsupported types (int maxFont(...)))");
        try {
            Solution1618_Maximum_Font_to_Fit_a_Sentence_in_a_Screen _tcSol = new Solution1618_Maximum_Font_to_Fit_a_Sentence_in_a_Screen();
            Object _res = _tcSol.maxFont("", 0, 0, new int[0], null);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
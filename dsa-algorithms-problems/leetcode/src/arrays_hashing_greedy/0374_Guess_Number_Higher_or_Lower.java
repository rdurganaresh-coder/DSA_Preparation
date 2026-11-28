package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;

/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is lower than the guess number
 *			      1 if num is higher than the guess number
 *               otherwise return 0
 * int guess(int num);
 */

class GuessGame {
    private int pick = 6; // Default picked number

    public void setPick(int pick) {
        this.pick = pick;
    }

    /**
     * @param num your guess
     * @return -1 if num is higher than the picked number (your guess is too high)
     *          1 if num is lower than the picked number (your guess is too low)
     *          0 if num is equal to the picked number
     */
    public int guess(int num) {
        return Integer.compare(pick, num);
    }
}


class Solution0374_Guess_Number_Higher_or_Lower extends GuessGame {
    public int guessNumber(int n) {
        int left = 1, right = n;
        while (left < right) {
            int mid = (left + right) >>> 1;
            if (guess(mid) <= 0) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int guessNumber(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0374_Guess_Number_Higher_or_Lower (unsupported types (int guessNumber(...)))");
        try {
            Solution0374_Guess_Number_Higher_or_Lower _tcSol = new Solution0374_Guess_Number_Higher_or_Lower();
            Object _res = _tcSol.guessNumber(0);
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
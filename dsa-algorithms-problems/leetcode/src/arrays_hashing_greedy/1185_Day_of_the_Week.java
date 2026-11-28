package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



import java.util.Calendar;

class Solution1185_Day_of_the_Week {
    private static final String[] WEEK
        = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

    public static String dayOfTheWeek(int day, int month, int year) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day);
        return WEEK[calendar.get(Calendar.DAY_OF_WEEK) - 1];
    }

    // ===== Generated test cases (fallback runner: no public instance method) =====
    public static void main(String[] args) {
        System.out.println("Running Solution1185_Day_of_the_Week (no public instance method)");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}
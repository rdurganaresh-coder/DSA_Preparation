package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;

import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     // Constructor initializes an empty nested list.
 *     public NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     public NestedInteger(int value);
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // Set this NestedInteger to hold a single integer.
 *     public void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     public void add(NestedInteger ni);
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */


// 1. Concrete NestedInteger class (required because deserialize calls `new NestedInteger(...)`)
class NestedInteger {
    private Integer value;
    private List<NestedInteger> list;

    // Constructor initializes an empty nested list
    public NestedInteger() {
        this.list = new ArrayList<>();
    }

    // Constructor initializes a single integer
    public NestedInteger(int value) {
        this.value = value;
    }

    public boolean isInteger() {
        return value != null;
    }

    public Integer getInteger() {
        return value;
    }

    public void setInteger(int value) {
        this.value = value;
        this.list = null;
    }

    public void add(NestedInteger ni) {
        if (this.list == null) {
            this.list = new ArrayList<>();
            this.value = null;
        }
        this.list.add(ni);
    }

    public List<NestedInteger> getList() {
        return list == null ? new ArrayList<>() : list;
    }

    @Override
    public String toString() {
        return isInteger() ? String.valueOf(value) : list.toString();
    }
}

class Solution0385_Mini_Parser {
    public NestedInteger deserialize(String s) {
        if ("".equals(s) || "[]".equals(s)) {
            return new NestedInteger();
        }
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }
        NestedInteger ans = new NestedInteger();
        int depth = 0;
        for (int i = 1, j = 1; i < s.length(); ++i) {
            if (depth == 0 && (s.charAt(i) == ',' || i == s.length() - 1)) {
                ans.add(deserialize(s.substring(j, i)));
                j = i + 1;
            } else if (s.charAt(i) == '[') {
                ++depth;
            } else if (s.charAt(i) == ']') {
                --depth;
            }
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (NestedInteger deserialize(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0385_Mini_Parser (unsupported types (NestedInteger deserialize(...)))");
        try {
            Solution0385_Mini_Parser _tcSol = new Solution0385_Mini_Parser();
            Object _res = _tcSol.deserialize("");
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
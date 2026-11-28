package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class SubrectangleQueries1476 {
    private int[][] g;
    private LinkedList<int[]> ops = new LinkedList<>();

    public SubrectangleQueries1476(int[][] rectangle) {
        g = rectangle;
    }

    public void updateSubrectangle(int row1, int col1, int row2, int col2, int newValue) {
        ops.addFirst(new int[] {row1, col1, row2, col2, newValue});
    }

    public int getValue(int row, int col) {
        for (var op : ops) {
            if (op[0] <= row && row <= op[2] && op[1] <= col && col <= op[3]) {
                return op[4];
            }
        }
        return g[row][col];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"SubrectangleQueries\",\"getValue\",\"updateSubrectangle\",\"getValue\",\"getValue\",\"updateSubrectangle\",\"getValue\",\"getValue\"] [[[[1,2,1],[4,3,4],[3,2,1],[1,1,1]]],[0,2],[0,0,3,2,5],[0,2],[3,1],[3,0,3,2,10],[3,1],[0,2]]");
        try {
            SubrectangleQueries1476 _o = new SubrectangleQueries1476(new int[][]{new int[]{1, 2, 1}, new int[]{4, 3, 4}, new int[]{3, 2, 1}, new int[]{1, 1, 1}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue(0, 2)));
            _o.updateSubrectangle(0, 0, 3, 2, 5);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue(0, 2)));
            _r.add(LeetCodeUtils.show(_o.getValue(3, 1)));
            _o.updateSubrectangle(3, 0, 3, 2, 10);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue(3, 1)));
            _r.add(LeetCodeUtils.show(_o.getValue(0, 2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,1,null,5,5,null,10,5]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "[\"SubrectangleQueries\",\"getValue\",\"updateSubrectangle\",\"getValue\",\"getValue\",\"updateSubrectangle\",\"getValue\"] [[[[1,1,1],[2,2,2],[3,3,3]]],[0,0],[0,0,2,2,100],[0,0],[2,2],[1,1,2,2,20],[2,2]]");
        try {
            SubrectangleQueries1476 _o = new SubrectangleQueries1476(new int[][]{new int[]{1, 1, 1}, new int[]{2, 2, 2}, new int[]{3, 3, 3}});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue(0, 0)));
            _o.updateSubrectangle(0, 0, 2, 2, 100);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue(0, 0)));
            _r.add(LeetCodeUtils.show(_o.getValue(2, 2)));
            _o.updateSubrectangle(1, 1, 2, 2, 20);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getValue(2, 2)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,1,null,100,100,null,20]");
        System.out.println();
    }
}

/**
 * Your SubrectangleQueries1476 object will be instantiated and called as such:
 * SubrectangleQueries1476 obj = new SubrectangleQueries1476(rectangle);
 * obj.updateSubrectangle(row1,col1,row2,col2,newValue);
 * int param_2 = obj.getValue(row,col);
 */
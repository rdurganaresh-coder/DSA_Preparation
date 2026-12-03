import util.*;

class ParkingSystem1603 {
    private int[] cnt;

    public ParkingSystem1603(int big, int medium, int small) {
        cnt = new int[] {0, big, medium, small};
    }

    public boolean addCar(int carType) {
        if (cnt[carType] == 0) {
            return false;
        }
        --cnt[carType];
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"ParkingSystem\", \"addCar\", \"addCar\", \"addCar\", \"addCar\"] [[1, 1, 0], [1], [2], [3], [1]]");
        try {
            ParkingSystem1603 _o = new ParkingSystem1603(1, 1, 0);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.addCar(1)));
            _r.add(LeetCodeUtils.show(_o.addCar(2)));
            _r.add(LeetCodeUtils.show(_o.addCar(3)));
            _r.add(LeetCodeUtils.show(_o.addCar(1)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, true, false, false]");
        System.out.println();
    }
}

/**
 * Your ParkingSystem1603 object will be instantiated and called as such:
 * ParkingSystem1603 obj = new ParkingSystem1603(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */
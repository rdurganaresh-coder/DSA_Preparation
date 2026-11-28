package util;

public class ArrayReaderImpl implements ArrayReader{

    private final int[] secret;
    private final int[] nums;

    public ArrayReaderImpl(int[] secret, int[] nums) {
        this.secret = secret;
        this.nums = nums;
    }

    @Override
    public int query(int a, int b, int c, int d) {
        // Validate strict ascending index rule: 0 <= a < b < c < d < nums.length
        if (a < 0 || a >= b || b >= c || c >= d || d >= nums.length) {
            throw new IllegalArgumentException(
                    String.format("Invalid query indices: (%d, %d, %d, %d)", a, b, c, d));
        }
        int sum = nums[a] + nums[b] + nums[c] + nums[d];
        if (sum == 0 || sum == 4) return 4;
        if (sum == 1 || sum == 3) return 2;
        return 0; // sum == 2 (two 0s and two 1s)
    }

    @Override
    public int length() {
        return nums.length;
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= secret.length) {
            return Integer.MAX_VALUE;
        }
        return secret[index];
    }
}

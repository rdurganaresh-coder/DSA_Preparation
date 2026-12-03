package util;


public class BigArray {
    private final int[] elements;

    public BigArray(int[] elements) {
        this.elements = elements;
    }

    public int at(long index) {
        if (index < 0 || index >= elements.length) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + elements.length);
        }
        return elements[(int) index];
    }

    public long size() {
        return elements.length;
    }
}

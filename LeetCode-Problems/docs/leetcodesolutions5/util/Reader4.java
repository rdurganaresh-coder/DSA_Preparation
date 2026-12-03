package util;
import java.util.list;
import java.util.arrayList;
import java.util.map;
import java.util.hashMap;
import java.util.set;
import java.util.hashSet;
import java.util.queue;
import java.util.arrayDeque;
import java.util.priorityQueue;
import java.util.collections;
import java.util.arrays;

public class Reader4 {
    private String source = "";
    private int cursor = 0;

    public Reader4() {}

    public Reader4(String source) {
        this.source = source != null ? source : "";
    }

    public void setSource(String source) {
        this.source = source != null ? source : "";
        this.cursor = 0;
    }

    public int read4(char[] buf4) {
        int count = 0;
        while (count < 4 && cursor < source.length()) {
            buf4[count++] = source.charAt(cursor++);
        }
        return count;
    }
}

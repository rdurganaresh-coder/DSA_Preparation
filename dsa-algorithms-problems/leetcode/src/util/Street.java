package util;

public class Street {
    private final int[] doors;
    private int pos = 0;

    public Street(int[] doors) {
        if (doors == null || doors.length == 0) {
            throw new IllegalArgumentException("doors must not be empty");
        }
        this.doors = doors.clone();
    }

    public void openDoor() {
        doors[pos] = 1;
    }

    public void closeDoor() {
        doors[pos] = 0;
    }

    public boolean isDoorOpen() {
        return doors[pos] == 1;
    }

    public void moveRight() {
        pos = (pos + 1) % doors.length;
    }

    public void moveLeft() {
        pos = (pos - 1 + doors.length) % doors.length;
    }
}

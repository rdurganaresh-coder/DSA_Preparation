package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.concurrent.Semaphore;


class H2O1117 {
    private Semaphore h = new Semaphore(2);
    private Semaphore o = new Semaphore(0);

    public H2O1117() {
    }

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        h.acquire();
        // releaseHydrogen.run() outputs "H". Do not change or remove this line.
        releaseHydrogen.run();
        o.release();
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        o.acquire(2);
        // releaseOxygen.run() outputs "O". Do not change or remove this line.
        releaseOxygen.run();
        h.release(2);
    }

    // ===== Generated test cases (fallback runner: design problem with custom inputs) =====
    public static void main(String[] args) {
        System.out.println("Running H2O1117 (design problem with custom inputs)");
        try {
            H2O1117 _tcSol = new H2O1117();
            _tcSol.hydrogen(null);
            System.out.println("  Output  : (void completed)");
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}
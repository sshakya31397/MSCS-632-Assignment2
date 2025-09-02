// Java: GC cleans unreachable objects; still possible to leak by holding references.

import java.util.ArrayList;
import java.util.List;

public class Part2Java {
    // Simulated "leak": a global cache that never releases references
    private static final List<byte[]> globalCache = new ArrayList<>();

    private static long usedMB() {
        Runtime rt = Runtime.getRuntime();
        return (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
    }

    public static void main(String[] args) {
        System.out.println("Used (MB) at start: " + usedMB());

        // Allocate a 10 MB chunk and drop the reference -> becomes unreachable
        byte[] temp = new byte[10 * 1024 * 1024];
        System.out.println("After 10MB alloc: " + usedMB() + " MB");
        temp = null;  // GC can reclaim this later

        // Simulated leak: store 10 x 1MB chunks in a static list (still reachable)
        for (int i = 0; i < 10; i++) {
            globalCache.add(new byte[1 * 1024 * 1024]);
        }
        System.out.println("After 'leaky' cache: " + usedMB() + " MB");

        // Hint the GC (not guaranteed)
        System.gc();

        // Memory for temp should be reclaimable; globalCache remains
        System.out.println("After System.gc(): " + usedMB() + " MB");
    }
}
public class Main {
    public static void main(String[] args) throws InterruptedException {

        // ================= NORMAL MAP TEST =================
        CustomHashMap<String, Integer> map = new CustomHashMap<>();

        System.out.println("=== PUT ===");
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        map.put("D", 4);

        System.out.println("A -> " + map.get("A"));
        System.out.println("B -> " + map.get("B"));
        System.out.println("C -> " + map.get("C"));
        System.out.println("D -> " + map.get("D"));

        System.out.println("\n=== UPDATE ===");
        map.put("A", 100);
        System.out.println("A -> " + map.get("A"));

        System.out.println("\n=== COLLISION TEST ===");
        map.put("Aa", 11);
        map.put("BB", 22);
        System.out.println("Aa".hashCode() + " -- " + "BB".hashCode());
        System.out.println("Aa -> " + map.get("Aa"));
        System.out.println("BB -> " + map.get("BB"));

        System.out.println("\n=== REMOVE ===");
        map.remove("B");
        System.out.println("B -> " + map.get("B"));

        System.out.println("\n=== REHASH TEST ===");
        map.put("E", 5);
        map.put("F", 6);
        map.put("G", 7);

        System.out.println("E -> " + map.get("E"));
        System.out.println("F -> " + map.get("F"));
        System.out.println("G -> " + map.get("G"));

        System.out.println("\n=== SIZE ===");
        System.out.println("Size -> " + map.size());

        // ================= THREAD SAFE TEST =================
        System.out.println("\n================ THREAD SAFE TEST ================");

        ThreadSafeHashMap<Integer, Integer> tsMap = new ThreadSafeHashMap<>();

        // 🔹 Multiple writers
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                tsMap.put(i, i);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1000; i < 2000; i++) {
                tsMap.put(i, i);
            }
        });

        // 🔹 Readers
        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 2000; i++) {
                tsMap.get(i);
            }
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 2000; i++) {
                tsMap.get(i);
            }
        });

        // Start threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        // Wait for completion
        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("Thread-safe map size -> " + tsMap.size());

        // ================= CONSISTENCY TEST =================
        System.out.println("\n=== CONSISTENCY CHECK ===");

        boolean isCorrect = true;
        for (int i = 0; i < 2000; i++) {
            if (tsMap.get(i) == null) {
                isCorrect = false;
                System.out.println("Missing key: " + i);
                break;
            }
        }

        System.out.println("All keys present? -> " + isCorrect);

        System.out.println("\nAll tests done ✅");
    }
}
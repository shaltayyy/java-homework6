public class Main {
    public static void main(String[] args) {
        System.out.println("Test Cache<String>");
        testStringCache();
        
        System.out.println("Test Cache<Integer>");
        testIntegerCache();
        
        System.out.println("Test edge cases");
        testEdgeCases();
    }
    
    public static void testStringCache() {
        Cache<String> cache = new Cache<>(3);
        
        cache.add("First");
        cache.add("Second");
        cache.add("Third");
        
        System.out.println("Cache: " + cache);
        System.out.println("First: " + cache.getFirst());
        System.out.println("Last: " + cache.getLast());
        
        cache.add("Fourth");
        System.out.println("After fourth: " + cache);
        
        System.out.println("Exists Second: " + cache.exists("Second"));
        System.out.println("Exists First: " + cache.exists("First"));
        
        System.out.println("Remove Second: " + cache.remove("Second"));
        System.out.println("After remove: " + cache);
        
        System.out.println("Index 0: " + cache.getItemByIndex(0));
        System.out.println("Index 5: " + cache.getItemByIndex(5));
    }
    
    public static void testIntegerCache() {
        Cache<Integer> cache = new Cache<>(4);
        
        cache.add(10);
        cache.add(20);
        cache.add(30);
        cache.add(40);
        
        System.out.println("Cache: " + cache);
        System.out.println("Size: " + cache.size());
        
        cache.add(20);
        System.out.println("After duplicate: " + cache);
        
        System.out.println("First: " + cache.getFirst());
        System.out.println("Last: " + cache.getLast());
        
        for (int i = 0; i < cache.size(); i++) {
            System.out.println("Element " + i + ": " + cache.getItemByIndex(i));
        }
    }
    
    public static void testEdgeCases() {
        Cache<String> empty = new Cache<>(2);
        System.out.println("First empty: " + empty.getFirst());
        System.out.println("Last empty: " + empty.getLast());
        System.out.println("Index 0 empty: " + empty.getItemByIndex(0));
        
        Cache<Integer> single = new Cache<>(1);
        single.add(100);
        System.out.println("Single: " + single);
        single.add(200);
        System.out.println("After second: " + single);
        
        System.out.println("Remove missing: " + single.remove(999));
    }
}

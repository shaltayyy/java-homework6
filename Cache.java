import java.util.LinkedList;

public class Cache<T> {
    private final int maxSize;
    private final LinkedList<T> items;
    
    public Cache(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Max size must be positive");
        }
        this.maxSize = maxSize;
        this.items = new LinkedList<>();
    }
    
    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        if (items.contains(item)) {
            items.remove(item);
        }
        
        items.addLast(item);
        
        if (items.size() > maxSize) {
            items.removeFirst();
        }
    }
    
    public boolean remove(T item) {
        return items.remove(item);
    }
    
    public boolean exists(T item) {
        return items.contains(item);
    }
    
    public T getFirst() {
        if (items.isEmpty()) {
            return null;
        }
        return items.getFirst();
    }
    
    public T getLast() {
        if (items.isEmpty()) {
            return null;
        }
        return items.getLast();
    }
    
    public T getItemByIndex(int index) {
        if (index < 0 || index >= items.size()) {
            return null;
        }
        return items.get(index);
    }
    
    public int size() {
        return items.size();
    }
    
    public boolean isEmpty() {
        return items.isEmpty();
    }
    
    @Override
    public String toString() {
        return items.toString();
    }
}

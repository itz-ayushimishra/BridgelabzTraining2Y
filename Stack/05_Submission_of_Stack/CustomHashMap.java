import java.util.LinkedList;

public class CustomHashMap {
    private static class Entry {
        int key, value;
        Entry(int key, int value) { this.key = key; this.value = value; }
    }

    private final LinkedList<Entry>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public CustomHashMap(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        buckets = (LinkedList<Entry>[]) new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) buckets[i] = new LinkedList<>();
    }

    private int index(int key) {
        return Math.floorMod(Integer.hashCode(key), buckets.length);
    }

    public void put(int key, int value) {
        LinkedList<Entry> bucket = buckets[index(key)];
        for (Entry entry : bucket) {
            if (entry.key == key) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
        size++;
    }

    public Integer get(int key) {
        for (Entry entry : buckets[index(key)]) {
            if (entry.key == key) return entry.value;
        }
        return null;
    }

    public void remove(int key) {
        LinkedList<Entry> bucket = buckets[index(key)];
        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).key == key) {
                bucket.remove(i);
                size--;
                return;
            }
        }
    }

    public int size() { return size; }

    public static void main(String[] args) {
        CustomHashMap map = new CustomHashMap(10);
        map.put(1, 100);
        map.put(11, 200); // collision handled by separate chaining
        System.out.println(map.get(1));
        System.out.println(map.get(11));
        map.remove(1);
        System.out.println(map.get(1)); // null
    }
}

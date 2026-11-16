package assignments.datastructures;

import java.util.Iterator;

import adt.Map;
import adt.OrderedPair;

/**
 * HashMap: A data structure representing a set of key-value pairs.
 * 
 * The keys form a mathematical set: they are intrinsically unordered,
 *  and every key is unique. No constraint is placed on the values
 *  (i.e. multiple keys may be associated with the same value).
 * 
 * @param <K> the key to look for
 * @param <V> the value to assign to key
 */
public class HashMap<K, V> implements Map<K, V> {

    private Vector<Vector<OrderedPair<K, V>>> buckets;
    private int N;                                      // Num of KVP in the map
    private static final int D = 5;                     // Max number of entries per bucket

    public HashMap(String string, int i) {
        this();
    }
    
    /**
     * Initialize an empty HashMap
     */
    public HashMap() {
        N = 0;
        buckets = new Vector<>();
        for (int i = 0; i < 10; i ++) buckets.push(new Vector<>());
    }

    /**
     * Hash function: takes any object and spits out array index
     * 
     * @param value the value to be hashed
     * @param tableLength the current length of bucket array
     * @return hashed index between 0 and (tableLength - 1)
     */
    private int hash(K value, int tableLength) {
        if (value == null) return 0;

        int hash = value.hashCode() % tableLength;
        
        if (hash < 0) hash += tableLength;

        return hash;
    }

    /**
     * Rehashes with twice as many buckets.
     */
    private void rehash() {
        Vector<Vector<OrderedPair<K, V>>> newBuckets = new Vector<>();

        int newSize = buckets.length() * 2;

        for (int i = 0; i < newSize; i ++) {
            newBuckets.push(new Vector<>());
        }

        for (int i = 0; i < buckets.length(); i ++) {
            for (OrderedPair<K, V> pair: buckets.at(i)) {
                int newIndex = hash(pair.first(), newSize);
                newBuckets.at(newIndex).push(pair);
            }
        }
        buckets = newBuckets;
    }

    /**
     * Creates an iterator that goes step by step
     * 
     * @return an iterator for everything in the map
     */
    public Iterator<OrderedPair<K, V>> iterator() {
        Vector<OrderedPair<K, V>> everythingVector = new Vector<>();

        for (int i = 0; i < buckets.length(); i ++) {
            for (OrderedPair<K, V> pair1: buckets.at(i)) {
                everythingVector.push(pair1);
            }
        }
        return everythingVector.iterator();
    }

    /**
     * Checks if the map contains a given key.
     * 
     * @param key the key to look for
     * @return true iff the map associates key to some value
     */
    public boolean contains(K key) {
        int currentIndex = hash(key, buckets.length());
        for (OrderedPair<K, V> pair: buckets.at(currentIndex)) {
            if (pair.first().equals(key)) return true;
        }
        return false;
    }

    /**
     * Fetch the value associated with a given key.
     * 
     * @param key the key to look for
     * @return the value associated with key, or null if key isn't in the map
     */
    public V get(K key) {
        int currentIndex = hash(key, buckets.length());
        for (OrderedPair<K, V> pair: buckets.at(currentIndex)) {
            if (pair.first().equals(key)) return pair.second();
        }
        return null;
    }

    /**
     * Compute the number of items in this collection.
     * 
     * @return the number of items
     */
    public int length() {
        return N;
    }

    /**
     * Insert or replace a key-value pair in the map.
     * 
     * @param key the key to look for
     * @param value the value to assign to key
     * @return the value previously associated with key, or null if key wasn't previously in map
     */
    public V put(K key, V value) {
        V oldValue = remove(key);

        int currentIndex = hash(key, buckets.length());
        Vector<OrderedPair<K, V>> bucket = buckets.at(currentIndex);

        // Rehash if needed
        while (bucket.length() >= D) {
            rehash();
            currentIndex = hash(key, buckets.length());
            bucket = buckets.at(currentIndex);
        }
        bucket.push(new KeyValuePair<>(key, value));
        
        N ++;

        return oldValue;
    }

    /**
     * Remove a key-value pair from the map.
     * 
     * @param key the key to look for
     * @return the value previously associated with key, or null if the key wasn't previously in the map
     */
    public V remove(K key) {
        int currentIndex = hash(key, buckets.length());
        
        for (int i = 0; i < buckets.at(currentIndex).length(); i ++) {
            if (buckets.at(currentIndex).at(i).first().equals(key)) {
                V oldValue = buckets.at(currentIndex).at(i).second();

                buckets.at(currentIndex).delete(i);

                N --;
                return oldValue;
            }
        }
        return null;
    }

    /**
     * Run validation tests.
     * @param args command-line args
     */
    public static void main(String[] args) {
        Map.validate(new HashMap<String, Integer>("",0));

        HashMap<Integer, Integer> testHashMap = new HashMap<>();

        for (int i = 0; i < 100; i += 1) {
            assert testHashMap.put(i, i) == null;
        }

        assert testHashMap.length() == 100;

        assert testHashMap.contains(25);
        assert testHashMap.contains(37);
        assert testHashMap.contains(59);
        assert testHashMap.contains(62);
        assert testHashMap.contains(79);
        assert testHashMap.contains(92);

        assert !testHashMap.contains(100);
        assert !testHashMap.contains(-1);

        assert testHashMap.get(37) == 37;
        assert testHashMap.get(99) == 99;

        assert testHashMap.put(37, 137) == 37;
        assert testHashMap.length() == 100;
        assert testHashMap.contains(37);
        assert testHashMap.get(37) == 137;

        System.out.println("HashMap passes all tests.");
    }
    
}
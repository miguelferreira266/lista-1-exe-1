
import java.util.*;
import java.util.function.*;

public class HashTableEncadeada<K,V> {
    static class Entry<K,V> { K key; V value; Entry<K,V> next; Entry(K k,V v){key=k;value=v;} }
    private final Entry<K,V>[] buckets;
    private final ToIntFunction<K> hashFunc;
    private int size = 0;

    @SuppressWarnings("unchecked")
    public HashTableEncadeada(int capacity, ToIntFunction<K> hashFunc) {
        this.buckets = (Entry<K,V>[]) new Entry[capacity];
        this.hashFunc = hashFunc;
    }
    private int index(K key){ int h = hashFunc.applyAsInt(key); if (h<0) h = -h; return h % buckets.length; }

    public void put(K key, V value) {
        int idx = index(key);
        Entry<K,V> e = buckets[idx];
        if (e == null) { buckets[idx] = new Entry<>(key, value); size++; return; }
        Entry<K,V> prev = null;
        while (e != null) {
            if (Objects.equals(e.key, key)) { e.value = value; return; }
            prev = e; e = e.next;
        }
        prev.next = new Entry<>(key, value); size++;
    }

    public V get(K key) {
        int idx = index(key);
        Entry<K,V> e = buckets[idx];
        while (e != null) { if (Objects.equals(e.key,key)) return e.value; e = e.next; }
        return null;
    }

    public boolean remove(K key) {
        int idx = index(key);
        Entry<K,V> e = buckets[idx], prev = null;
        while (e != null) {
            if (Objects.equals(e.key,key)) {
                if (prev == null) buckets[idx] = e.next; else prev.next = e.next;
                size--; return true;
            }
            prev = e; e = e.next;
        }
        return false;
    }

    public void forEachBucket(BiConsumer<Integer,List<Map.Entry<K,V>>> consumer){
        for (int i=0;i<buckets.length;i++) consumer.accept(i, bucketEntries(i));
    }

    public List<Map.Entry<K,V>> bucketEntries(int idx) {
        List<Map.Entry<K,V>> list = new ArrayList<>();
        Entry<K,V> e = buckets[idx];
        while (e != null) { list.add(new AbstractMap.SimpleEntry<>(e.key,e.value)); e = e.next; }
        return list;
    }
}

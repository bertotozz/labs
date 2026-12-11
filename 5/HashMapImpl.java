import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class HashMapImpl<V> implements HashMap<String, V> {

  private static final int TABLE_SIZE = 300007;
  private static final int A = 31;

  private final List<LinkedList<Entry<V>>> table = new ArrayList<>(TABLE_SIZE);

  public HashMapImpl() {
    for (int i = 0; i < TABLE_SIZE; i++) {
      table.add(new LinkedList<>());
    }
  }

  @Override
  public void put(String key, V value) {
    LinkedList<Entry<V>> bucket = findBucket(key);
    for (Entry<V> entry : bucket) {
      if (entry.key.equals(key)) {
        entry.value = value;
        return;
      }
    }
    bucket.add(new Entry<>(key, value));
  }

  @Override
  public V getValue(String key) {
    for (Entry<V> entry : findBucket(key)) {
      if (entry.key.equals(key)) {
        return entry.value;
      }
    }
    return null;
  }

  @Override
  public V delete(String key) {
    LinkedList<Entry<V>> bucket = findBucket(key);
    for (Entry<V> entry : bucket) {
      if (entry.key.equals(key)) {
        bucket.remove(entry);
        return entry.value;
      }
    }
    return null;
  }

  private LinkedList<Entry<V>> findBucket(String key) {
    return table.get((int) hashByString(key));
  }

  private long hashByString(String value) {
    long hash = 0;
    for (int i = 0; i < value.length(); i++) {
      hash = (hash * A + value.charAt(i)) % TABLE_SIZE;
    }
    return hash;
  }
}

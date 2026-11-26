
public interface Map<K, V> {
	
	boolean delete(K key);
	
	boolean insert(K key, V value);
	
	V get(K key);
	
	boolean modify(K key, V value);
}

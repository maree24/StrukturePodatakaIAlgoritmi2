
public class OHashMap<K, V> implements Map<K, V>{
	
	private static final int DEFAULT_SIZE = 101;
	
	private static class Node {
		
		Object key;
		Object value;
		Node next;
		
		public Node(Object key, Object value) {
			this.key = key;
			this.value = value;
		}
	}
	
	private Node[] table;
	
	public OHashMap(int size) {
		
		if (size <= 0) 
			throw new IllegalArgumentException("size <= 0");
		
		table = new Node[size];
	}
	
	public OHashMap() {
		this(DEFAULT_SIZE);
	}
	
	private int hash(Object o) {
		
		if (o == null)
			throw new IllegalArgumentException("object is null");
		
		return Math.abs(o.hashCode() % table.length);
	}
	
	private Node[] searchCollisionChain(K key, int hashValue) {
		
		Node current = table[hashValue];
		Node prev = null;
		
		while (current != null) {
			
			if (current.key.equals(key)) {
				Node[] res = new Node[2];
				res[0] = prev;
				res[1] = current;
				return res;
			}
			
			prev = current;
			current = current.next;
		}
		
		return null;
	}
	
	public V get(K key) {
		
		int hashValue = hash(key);
		
		Node[] res = searchCollisionChain(key, hashValue);
		
		if (res == null)
			return null;
		
		if (res[1] != table[hashValue]) {
			
			res[0].next = res[1].next;
			res[1].next = table[hashValue];
			table[hashValue] = res[1];
		}
		
		return (V) res[1].value;
	}
	
	public boolean insert(K key, V value) {
		
		int hashValue = hash(key);
		Node[] res = searchCollisionChain(key, hashValue);
		
		if (res != null)
			return false;
		
		Node newElement = new Node(key, value);
		
		newElement.next = table[hashValue];
		table[hashValue] = newElement;
		
		return true;
	}
	
	public boolean delete(K key) {
		
		int hashValue = hash(key);
		Node[] res = searchCollisionChain(key, hashValue);
		
		if (res == null)
			return false;
		
		if (res[1] == table[hashValue]) {
			table[hashValue] = table[hashValue].next;
		}
		else {
			res[0].next = res[1].next;
		}
		
		return true;
	}
	
	public boolean modify(K key, V value) {
		
		int hashValue = hash(key);
		
		Node[] res = searchCollisionChain(key, hashValue);
		
		if (res == null)
			return false;
		
		res[1].value = value;
		
		return true;
	}
}

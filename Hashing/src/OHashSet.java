
public class OHashSet<T> implements Set<T> {
	
	
	private static class Node {
		
		Object value;
		Node next;
		
		public Node(Object value) {
			this.value = value;
		}
	}
	
	private static final int DEFAULT_SIZE = 100;
	
	private Node[] table;
	
	public OHashSet(int size) {
		
		if (size <= 0)
			throw new IllegalArgumentException("size <= 0");
		
		this.table = new Node[size];
	}
	
	public OHashSet() {
		this(DEFAULT_SIZE);
	}
	
	private int hash(Object o) {
		
		if (o == null)
			throw new IllegalArgumentException("object is null");
		
		return Math.abs(o.hashCode() % table.length);
	}
	
	private Node[] searchColissionChain(T element, int hashValue) {
		
		Node current = table[hashValue];
		Node prev = null;
		
		while (current != null) {
			
			if (current.value.equals(element)) {
				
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
	
	public boolean member(T element) {
		
		return searchColissionChain(element, hash(element)) != null;
	}
	
	public boolean remove(T element) {
		
		int hashValue = hash(element);
		Node[] res = searchColissionChain(element, hashValue);
		
		if (res == null)
			return false;
		
		if (res[1] == table[hashValue]) {
			
			table[hashValue] = table[hashValue].next;
		}
		else
			res[0].next = res[1].next;
		
		return true;
	}
	
	public boolean insert(T element) {
		
		int hashValue = hash(element);
		Node[] res = searchColissionChain(element, hashValue);
		
		if (res != null)
			return false;
		
		Node newElement = new Node(element);
		
		newElement.next = table[hashValue];
		table[hashValue] = newElement;
		
		return true;
	}
}



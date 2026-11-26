
public class CHashSet<T> implements Set<T>{
	
	private static final int DEFAULT_SIZE = 101;
	
	private enum Status {
		OCCUPIED, EMPTY, DELETED
	};
	
	private Object[] table;
	private Status[] status;
	private int numElements;
	
	public CHashSet(int size) {
		
		if (size <= 0 )
			throw new IllegalArgumentException("size <= 0");
		
		reset(size);
	}
	
	private void reset(int size) {
		table = new Object[size];
		status = new Status[size];
		
		for (int i = 0; i < size; i++) {
			status[i] = Status.EMPTY;
		}
		
		numElements = 0;
	}
	
	private int hash(Object o) {
		
		if (o == null)
			throw new IllegalArgumentException("size <= 0");
		
		return Math.abs(o.hashCode() % table.length);
	}
	
	public CHashSet() {
		this(DEFAULT_SIZE);
	}
	
	private int searchCollisionChain(T element, int hashValue) {
		
		int i = 0;
		int currentPosition = hashValue;
		int maxChainLength = (table.length - 1) / 2;
		
		while (i <= maxChainLength && status[currentPosition] != Status.EMPTY) {
			
			if (status[currentPosition] == Status.OCCUPIED) {
				
				if (table[currentPosition].equals(element))
					return currentPosition;
			}
			
			i++;
			currentPosition = (hashValue + i * i) % table.length;
		}
		
		return -1;
	}
	
	public boolean member(T element) {
		
		return searchCollisionChain(element, hash(element)) >= 0;
	}
	
	public boolean remove(T element) {
		
		int position = searchCollisionChain(element, hash(element));
		
		if (position == -1)
			return false;
		
		status[hash(element)] = Status.DELETED;
		numElements--;
		
		return true;
	}
	
	public boolean insert(T element) {
		
		int hashValue = hash(element);
		
		int i = 0;
		int maxChainLength = (table.length - 1) / 2;
		boolean endOfChain = false;
		int firstAvailablePosition = -1;
		
		while (i <= maxChainLength && !endOfChain) {
			
			int currentPosition = (hashValue + i * i) % table.length;
			
			if (status[currentPosition] == Status.OCCUPIED) {
				
				if (table[currentPosition].equals(element))
					return false;
			}
			else {
				
				if (firstAvailablePosition == -1)
					firstAvailablePosition = currentPosition;
				
				if (status[currentPosition] == Status.EMPTY)
					endOfChain = true;
			}
		}
		
		if (firstAvailablePosition == -1 || loadFactor() > 0.7) {
			
			expand();
			hashValue = hash(element);
			add(element, hashValue);
		} 
		else {
			status[firstAvailablePosition] = Status.OCCUPIED;
			table[firstAvailablePosition] = element;
			numElements++;
		}
		
		return true;
	}


	private void add(T element, int hashValue) {
		
		boolean positionFound = false;
		int i = 0;
		
		while (!positionFound) {
			
			int currentPosition = (hashValue + i * i) % table.length;
			
			if (status[currentPosition] != Status.OCCUPIED) {
				
				status[currentPosition] = Status.OCCUPIED;
				table[currentPosition] = element;
				numElements++;
				positionFound = true;
			}
			else
				i++;
		}
		
	}

	private void expand() {
		
		int oldSize = table.length;
		int newSize = 2 * oldSize;
		
		while (!isPrime(newSize))
			newSize++;
		
		Object[] oldTable = new Object[oldSize];
		Status[] oldStatus = new Status[oldSize];
		
		for (int i = 0; i < oldSize; i++) {
			oldTable[i] = table[i];
			oldStatus[i] = status[i];
		}
		
		reset(newSize);
		
		for (int i = 0; i < oldSize; i++) {
			
			if (oldStatus[i] == Status.OCCUPIED) {
				
				T element = (T) oldTable[i];
				add(element, hash(element));
			}
		}
		
		oldTable = null;
		oldStatus = null;
	}
	
	private boolean isPrime(int num) {
		
		for (int i = 2; i * i <= num; i++) {
			
			if (num % i == 0)
				return false;
		}
		
		return true;
	}

	private double loadFactor() {
		
		return (double) numElements / (double) table.length;
	}
	
}

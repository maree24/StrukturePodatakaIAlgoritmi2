
public interface PriorityQueue<T extends Comparable<T>> {
	
	T delMax();
	
	void insert(T element);
	
	T max();
	
	int size();
	
	boolean isEmpty();
}

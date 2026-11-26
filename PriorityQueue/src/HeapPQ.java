import java.util.ArrayList;
import java.util.NoSuchElementException;

public class HeapPQ<T extends Comparable<T>> implements PriorityQueue<T>{
	
	private ArrayList<T> queue;
	private static final int DEFAULT_SIZE = 100;
	
	public HeapPQ(int size) {
		
		if (size <= 0)
			throw new IllegalArgumentException("size <= 0");
		
		queue = new ArrayList<>(size);
	}
	
	public HeapPQ() {
		this(DEFAULT_SIZE);
	}
	
	public boolean isEmpty() {
		return queue.size() == 0;
	}
	
	public int size() {
		return queue.size();
	}
	
	public T max() {
		return queue.get(0);
	}
	
	public T delMax() {
		
		if (queue.size() == 0)
			throw new NoSuchElementException("prazan queue");
		
		T max = queue.get(0);
		
		swap(0, queue.size() - 1);
		queue.removeLast();
		restoreHeapProperty();
		
		return max;
	}

	private void restoreHeapProperty() {
		
		int parentIndex = 0;
		boolean heapRestored = false;
		
		while (!heapRestored) {
			
			int maxSonIndex = getMaxSon(parentIndex);
			
			if (maxSonIndex == -1) {
				heapRestored = true;
			}
			else {
				
				if (queue.get(parentIndex).compareTo(queue.get(maxSonIndex)) < 0) {
					
					swap(parentIndex, maxSonIndex);
					
					parentIndex = maxSonIndex;
				}
				else
					heapRestored = true;
			}	
		}
	}

	private int getMaxSon(int parentIndex) {
		
		int son1Index = 2 * parentIndex + 1;
		int son2Index = 2 * parentIndex + 2;
		int maxSonIndex = -1;
		
		if (son1Index < queue.size())
			maxSonIndex = son1Index;
		
		if (son2Index < queue.size()) {
			
			if (queue.get(son2Index).compareTo(queue.get(son1Index)) > 0)
				maxSonIndex = son2Index;
		}
		
		return maxSonIndex;
	}

	private void swap(int i, int j) {
		
		T tmp = queue.get(j);
		queue.set(j, queue.get(i));
		queue.set(i, tmp);
	}
	
	public void insert(T element) {
		
		queue.add(element);
		restoreHeapProperty(queue.size() - 1);
	}

	private void restoreHeapProperty(int sonIndex) {
		
		boolean heapRestored = false;
		int parentIndex = (sonIndex - 1) / 2;
		
		while (!heapRestored && sonIndex > 0) {
			
			if (queue.get(parentIndex).compareTo(queue.get(sonIndex)) < 0) {
				
				swap(parentIndex, sonIndex);
				
				sonIndex = parentIndex;
				parentIndex = (sonIndex - 1) / 2;
			}
			else
				heapRestored = true;
		}
	}
}

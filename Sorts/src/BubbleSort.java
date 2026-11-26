
public class BubbleSort {
	
	// verzija 1
	public static <T extends Comparable<T>> void sort(T[] arr)  {
		
		for (int i = arr.length - 1; i > 0; i--) {
			
			for (int j = 0; j < i; j++) {
				
				if (arr[j].compareTo(arr[j + 1]) > 0) {
					
					T tmp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = tmp;
				}
			}
		}
	}
	
	// verzija 2
	public static <T extends Comparable<T>> void sort2(T[] arr) {
		
		for (int i = 0; i < arr.length -1; i++) {
			
			for (int j = arr.length - 1; j > i; j--) {
				
				if (arr[j].compareTo(arr[j - 1]) < 0) {
					
					T tmp = arr[j];
					arr[j] = arr[j - 1];
					arr[j - 1] = tmp;
				}
			}
		}
	}
	
	// verzija 3
	public static <T extends Comparable<T>> void sort3(T[] arr) {
		
		for (int i = arr.length - 1; i > 0; i--) {
			
			boolean exchOccured = false;
			
			for (int j = 0; j < i; j++) {
				
				if (arr[j].compareTo(arr[j + 1]) > 0) {
					
					T tmp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = tmp;
					exchOccured = true;
				}
			}
			
			if (!exchOccured)
				break;
		}
	}
}

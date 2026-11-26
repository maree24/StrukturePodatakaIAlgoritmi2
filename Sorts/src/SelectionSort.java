
public class SelectionSort {

	// verzija 1
	public static <T extends Comparable<T>> void sort(T[] arr) {
		
		for (int i = arr.length - 1; i > 0; i--) {
			
			int max = 0;
			
			for (int j = 1; j <= i; j++) {
				
				if (arr[j].compareTo(arr[max]) > 0)
					max = j;
			}
			
			if (i != max) {
				T tmp = arr[i];
				arr[i] = arr[max];
				arr[max] = tmp;
			}
		}
	}
	
	// verzija 2
	public static <T extends Comparable<T>> void sort2(T[] arr) {
		
		for (int i = 0; i < arr.length - 1; i++) {
			
			int min = i;
			
			for (int j = i + 1; j < arr.length; j++) {
				
				if (arr[j].compareTo(arr[min]) < 0)
					min = j;
			}
			
			if (i != min) {
				T tmp = arr[i];
				arr[i] = arr[min];
				arr[min] = tmp;
			}
		}
	}
}


public class InsertionSort {
	
	// verzija 1
	public static <T extends Comparable<T>> void sort(T[] arr) {
		
		for (int i = 1; i < arr.length; i++) {
			
			if (arr[i].compareTo(arr[i - 1]) < 0) {
				
				T current = arr[i];
				int j = i - 1;
				
				while (j >= 0 && arr[j].compareTo(current) > 0) {
					arr[j + 1] = arr[j];
					j--;
				}
				
				arr[j + 1] = current;
			}
		}
	}
	
	// verzija 2
	public static <T extends Comparable<T>> void sort2(T[] arr) {
		
		for (int i = 1; i < arr.length; i++) {
			
			T current = arr[i];
			int j = i - 1;
			
			while (j >= 0 && arr[j].compareTo(current) > 0) {
				
				arr[j + 1] = arr[j];
				j--;
			}
			
			arr[j + 1] = current;
		}
	}
	
	// verzija 3 
	
	public static <T extends Comparable<T>> void sort3(T[] arr) {
		
		int min = 0;
		
		for (int i = 1; i < arr.length; i++) {
			
			if (arr[i].compareTo(arr[min]) < 0)
				min = i;
		}
		
		if (min != 0) {
			T tmp = arr[0];
			arr[0] = arr[min];
			arr[min] = tmp;
		}
		
		for (int i = 2; i < arr.length; i++) {
			
			T current = arr[i];
			int j = i - 1;
			
			while (arr[j].compareTo(current) > 0) {
				arr[j + 1] = arr[j];
				j--;
			}
			
			arr[j + 1] = current;
		}
	}
}

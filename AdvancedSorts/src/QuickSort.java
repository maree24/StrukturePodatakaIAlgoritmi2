
public class QuickSort {
	
	
	public static <T extends Comparable<T>> void sort(T[] arr) {
		sort(arr, 0, arr.length - 1);
	}

	private static <T extends Comparable<T>> void sort(T[] arr, int l, int h) {
		
		if (l < h) {
			
			int j = partitionLomuto(arr, l, h);
			sort(arr, l, j - 1);
			sort(arr, j + 1, h);
		}
	}

	// hoarova sema
	private static <T extends Comparable<T>> int partitionHoare(T[] arr, int l, int h) {
		
		T pivot = arr[l];
		int i = l + 1;
		int j = h;
		
		while (i <= j) {
			
			while (i <= h && arr[i].compareTo(pivot) < 0) i++;
			while (j >= l + 1 && arr[j].compareTo(pivot) > 0) j--;
			
			if (i <= j) {
				
				T tmp = arr[i];
				arr[i] = arr[j];
				arr[j] = tmp;
				
				i++;
				j--;
			}
		}
		
		arr[l] = arr[j];
		arr[j] = pivot;
		
		return j;
	}
	
	// lomutova sema
	private static <T extends Comparable<T>> int partitionLomuto(T[] arr, int l, int h) {
		
		T pivot = arr[h];
		int ltePivot = l - 1;
		
		for (int i = l; i < h; i++) {
			
			if (arr[i].compareTo(pivot) <= 0) {
							
				ltePivot++;
							
				T tmp = arr[ltePivot];
				arr[ltePivot] = arr[i];
				arr[i] = tmp;
			}
		}
		
		int placeForPivot = ltePivot + 1;
		
		T tmp = arr[placeForPivot];
		arr[placeForPivot] = arr[h];
		arr[h] = tmp;
		
		return placeForPivot;
	}
	
	// pivot na sredini
	public static <T extends Comparable<T>> void centerPivot(T[] arr) {
		centerPivot(arr, 0, arr.length - 1);
	}
	
	private static <T extends Comparable<T>> void centerPivot(T[] arr, int l, int h) {
		
		T pivot = arr[(h + l) / 2];
		int i = l;
		int j = h;
		
		while (i <= j) {
			
			while (arr[i].compareTo(pivot) < 0) i++;
			while (arr[j].compareTo(pivot) > 0) j--;
			
			if (i <= j) {
				
				T tmp = arr[i];
				arr[i] = arr[j];
				arr[j] = tmp;
				
				i++;
				j--;
			}
		}
		
		if (l < j) sort(arr, l, j);
		if (i < h) sort(arr, i, h);
	}
}

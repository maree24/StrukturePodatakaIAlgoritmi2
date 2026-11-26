
public class BruteForce {
	
	public static <T extends Comparable<T>> void sort(T[] arr) {
		
		for (int i = 1; i < arr.length; i++) {
			
			for (int j = 0; j < i; j++) {
				
				if (arr[j].compareTo(arr[i]) > 0) {
					
					T tmp = arr[j];
					arr[j] = arr[i];
					arr[i] = tmp;
				}
			}
		}
	}
}

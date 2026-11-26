package Queen;

public class NQueensMin {
	
	private int n;
	private int[] table;
	private int slCounter;
	
	private int[] availableCell;
	
	public NQueensMin(int n) {
		
		this.n = n;
		this.table = new int[n];
		this.availableCell = new int[n];
		slCounter = 0;
	}
	
	private void printSolution() {
			
		slCounter++;
			
		System.out.println("Solution number: " + slCounter);
			
		for (int i = 0; i < n; i++) {
				
			for (int j = 0; j < n; j++) {
					
				if (table[i] == j)
					System.out.print("X ");
				else
					System.out.print("- ");
			}
			System.out.println();
		}
		System.out.println();
	}
	
	public void find() {
		
		availableCell[0] = 0;
		int currentRow = 0;
		
		while (currentRow >= 0) {
			
			while (availableCell[currentRow] < n) {
				
				table[currentRow] = availableCell[currentRow];
				availableCell[currentRow]++;
				updateFirstAvailableCell(currentRow);
				
				if (currentRow == n - 1)
					printSolution();
				else {
					
					currentRow++;
					availableCell[currentRow] = 0;
					updateFirstAvailableCell(currentRow);
				}
			}
			
			currentRow--;
		}
	}

	private void updateFirstAvailableCell(int currentRow) {
		
		
		for (int j = availableCell[currentRow]; j < n; j++) {
			
			boolean available = true;
			
			for (int i = 0; i < currentRow; i++) {
				
				if (table[i] == j || Math.abs(i - currentRow) == Math.abs(table[i] - j)) {
					
					available = false;
					break;
				}
			}
			
			if (available) {
				availableCell[currentRow] = j;
				return;
			}
		}
		
		availableCell[currentRow] = n;
		return;
	}

	
}

package Queen;

public class NQueensRecursive {
	
	private int n;
	private int[] table;
	private int slCounter;
	
	public NQueensRecursive(int n) {
		this.n = n;
		this.table = new int[n];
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
		find(0);
	}

	private void find(int currentRow) {
		
		if (currentRow == n)
			printSolution();
		else {
			
			for (int i = 0; i < n; i++) {
				
				if (availableCell(currentRow, i)) {
					
					table[currentRow] = i;
					find(currentRow + 1);
				}
			}
		}
	}

	private boolean availableCell(int currentRow, int currentCollum) {
		
		for (int i = 0; i < currentRow; i++) {
			
			if (table[i] == currentCollum 
					|| Math.abs(i - currentRow) == Math.abs(table[i] - currentCollum)) {
				return false;
			}
		}
		
		return true;
	}
	
}

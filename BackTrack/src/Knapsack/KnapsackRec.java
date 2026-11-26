package Knapsack;

public class KnapsackRec {
	
	private int knapSackWeight;
	private Item[] items;
	private boolean[] in;
	
	private boolean[] maxConfiguration;
	private int maxProfit;
	
	
	public KnapsackRec(int knapSackWeight, Item[] items) {
		
		this.knapSackWeight = knapSackWeight;
		this.items = items;
		this.in = new boolean[items.length];
		this.maxConfiguration = new boolean[items.length];
		this.maxProfit = 0;
	}
	
	public void find() {
		find(0, 0, 0);
	}
	
	private void find(int k, int currentProfit, int currentWeight) {
			
		if (k == items.length) {
			
			if (currentProfit > maxProfit) {
				
				maxProfit = currentProfit;
				
				for (int i = 0; i < items.length; i++)
					maxConfiguration[i] = in[i];
			}
		}
		else {
			
			if (items[k].getWeight() + currentProfit <= knapSackWeight) {
				
				in[k] = true;
				find (k + 1, currentProfit + items[k].getProfit(), 
						currentWeight + items[k].getWeight());
			}
			
			in[k] = false;
			find(k + 1, currentProfit, currentWeight);
		}
	}
	
	public void printSolution() {
		
		System.out.println("Maxprofit = " + maxProfit);
		System.out.println("Solution: ");
		
		for (int i = 0; i < items.length; i++) {
			
			if (maxConfiguration[i])
				System.out.println(items[i]);
		}
	}
}

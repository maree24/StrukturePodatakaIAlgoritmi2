package Knapsack;

import java.util.Arrays;

public class KnapsackBB {
	
	private int knapSackWeight;
	private Item[] items;
	private boolean[] in;
	
	private int maxProfit;
	private boolean[] maxConfiguration;
	
	public KnapsackBB(int knapSackWeight, Item[] items) {
		
		this.items = items;
		this.knapSackWeight = knapSackWeight;
		this.in = new boolean[items.length];
		this.maxConfiguration = new boolean[items.length];
	}
	
	public void find() {
		Arrays.sort(items);
		find(0, 0, 0);
	}
	
	private void find(int k, int currentWeight, int currentProfit) {
		
		if (k == items.length) {
			
			if (currentProfit > maxProfit)
				updateBestConfiguration(currentProfit);
		}
		else {
			
			if (currentWeight + items[k].getWeight() <= knapSackWeight) {
				
				int nextWeight = currentWeight + items[k].getWeight();
				int nextProfit = currentProfit + items[k].getProfit();
				
				double boundAdd = nextProfit + bound(k + 1, knapSackWeight - nextWeight);
				
				if (boundAdd > maxProfit) {
					
					in[k] = true;
					find(k + 1, nextWeight, nextProfit);
				}
			}
			
			double boundSkip = currentProfit + bound(k + 1, knapSackWeight - currentWeight);
			
			if (boundSkip > maxProfit) {
				
				in[k] = false;
				find(k + 1, currentWeight, currentProfit);
			}
		}
	}
	
	private double bound(int k, int weight) {
		
		int sumW = 0;
		double profit = 0.0;
		
		while (k < items.length && sumW + items[k].getWeight() <= weight) {
			
			sumW += items[k].getWeight();
			profit += items[k].getProfit();
			k++;
		}
		
		if (k < items.length) {
			
			double fraction = (double) (weight - sumW) / (double) items[k].getWeight();
			
			profit += items[k].getProfit() * fraction;
		}
		
		return profit;
	}

	private void updateBestConfiguration(int currentProfit) {
		
		maxProfit = currentProfit;
		
		for (int i = 0; i < items.length; i++) {
			
			maxConfiguration[i] = in[i];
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

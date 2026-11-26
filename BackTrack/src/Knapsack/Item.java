package Knapsack;

public class Item implements Comparable<Item>{

	
	private int profit;
	private int weight;
	
	public Item(int profit, int weight) {
		this.profit = profit;
		this.weight = weight;
	}

	public int getProfit() {
		return profit;
	}

	public int getWeight() {
		return weight;
	}

	@Override
	public String toString() {
		return "Item [" + profit + ", " + weight + "]";
	}
	
	public int compareTo(Item other) {
		
		double dp = (double) this.profit / (double) this.weight;
		double dpo = (double) other.profit / (double) other.weight;
		
		if (dp > dpo) 
			return -1;
		else if (dp < dpo) 
			return 1;
		else
			return 0;
	}
}

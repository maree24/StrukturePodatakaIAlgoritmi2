import java.util.LinkedList;

public class KnapsackDP {

	private int knapSackWeight;
	private Item[] items;
	private int[][] mp;
	
	public KnapsackDP(int knapSackWeight, Item[] items) {
		
		this.knapSackWeight = knapSackWeight;
		this.items = items;
		this.mp = new int[items.length][knapSackWeight + 1];
	}
	
	public int findMaxProfit() {
		
		for (int i = 0; i < items.length; i++) {
			
			mp[i][0] = 0;
		}
		
		for (int j = 0; j <= knapSackWeight; j++) {
			
			if (items[0].getWeight() <= j) {
				
				mp[0][j] = items[0].getProfit();
			}
			else
				mp[0][j] = 0;
		}
		
		
		for (int i = 1; i < items.length; i++) {
			
			for (int j = 1; j <= knapSackWeight; j++) {
				
				int profitAdd = 0;
				
				if (items[i].getWeight() <= j) {
					
					profitAdd = items[i].getProfit() + mp[i - 1][j - items[i].getWeight()];
				}
				
				int profitSkip = mp[i - 1][j];
				
				mp[i][j] = Math.max(profitAdd, profitSkip);
			}
		}
		
		return mp[items.length - 1][knapSackWeight];
	}
	
	public LinkedList<Item> getAddedItems() {
		
		LinkedList<Item> l = new LinkedList<Item>();
		
		int i = items.length - 1;
		int j = knapSackWeight;
		
		while (i > 0) {
			
			if (mp[i][j] != mp[i - 1][j]) {
				
				l.addFirst(items[i]);
				j -= items[i].getWeight();
			}
			
			i--;
		}
		
		if (j > 0 && items[0].getWeight() <= j) {
			
			l.addFirst(items[0]);
		}
		
		return l;
	}
}

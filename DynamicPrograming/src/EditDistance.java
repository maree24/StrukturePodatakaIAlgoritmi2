import java.util.Stack;

public class EditDistance {
	
	private String s1;
	private String s2;
	
	private int[][] d;
	
	
	public EditDistance(String s1, String s2) {
		
		this.s1 = s1;
		this.s2 = s2;
		this.d = new int[s1.length() + 1][s2.length() + 1];
		computeDistance();
	}
	
	private void computeDistance() {
		
		for (int i = 0; i <= s1.length(); i++) d[i][0] = i;
		for (int i = 0; i <= s2.length(); i++) d[0][i] = i;
		
		for (int i = 1; i <= s1.length(); i++) {
			
			for (int j = 1; j <= s2.length(); j++) {
				
				char c1 = s1.charAt(i - 1);
				char c2 = s2.charAt(j - 1);
				
				if (c1 == c2) {
					
					d[i][j] = d[i - 1][j - 1];
				}
				else {
					
					int dAdd = d[i][j - 1];
					int dDel = d[i - 1][j];
					int dSub = d[i - 1][j - 1];
					
					d[i][j] = 1 + min3(dAdd, dDel, dSub);
				}
			}
		}	
	}
	
	public void getExplanation() {
		
		Stack<String> messages = new Stack<String>();
		
		int i = s1.length();
		int j = s2.length();
		
		int[] di = {-1, -1, 0};
		int[] dj = {-1, 0, -1};
		
		while (d[i][j] > 0) {
			
			int min = Integer.MAX_VALUE;
			int minIndex = -1;
			
			for (int k = 0; k < di.length; k++) {
				
				if (i + di[k] >= 0 && j + dj[k] >= 0) {
					
					if (d[i + di[k]][j + dj[k]] < min) {
						
						min = d[i + di[k]][j + dj[k]];
						minIndex = k;
					}
				}
			}
			
			if (minIndex == 0) {
				
				if (d[i][j] != d[i -1][j - 1]) {
					
					messages.push(s1.charAt(i - 1) + " ---> " + s2.charAt(j - 1));
				}
				i--;
				j--;
			}
			else if (minIndex == 1) {
				
				messages.push(s1.charAt(i - 1) + " deleted");
				i--;
			}
			else {
				
				messages.push(s2.charAt(j - 1) + " inserted");
				j--;
			}
		}
		
		if (messages.isEmpty())
			System.out.println("Identical strings");
		else {
			
			while (messages.isEmpty()) {
				System.out.println(messages.pop());
			}
		}
	}
	
	private int min3(int a, int b, int c) {
		
		int min = a;
		
		if (b < min) min = b;
		if (c < min) min = c;
		
		return min;
	}

}

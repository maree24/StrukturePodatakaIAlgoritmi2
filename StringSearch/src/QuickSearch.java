import java.util.HashMap;

public class QuickSearch {
	
	private String pattern;
	private int largeShift;
	private HashMap<Character, Integer> shiftMap;
	
	public QuickSearch(String pattern) {
		
		this.pattern = pattern;
		largeShift = pattern.length() + 1;
		shiftMap = new HashMap<>();
		
		int shift = 1;
		
		for (int i = pattern.length() - 1; i >= 0; i--) {
			
			char c = pattern.charAt(i);
			
			if (!shiftMap.containsKey(c)) {
				shiftMap.put(c, shift);
			}
			
			shift++;
		}
	}
	
	private int shift(char c) {
		
		Integer i = shiftMap.get(c);
		
		return i == null ? largeShift : i;
	}
	
	public int search(String text) {
		
		if (pattern.length() > text.length())
			throw new IllegalArgumentException("pattern duzi od teksta");
		
		int lastAlign = text.length() - pattern.length();
		int i = 0;
		
		do {
			
			boolean match = true;
			int j = 0;
			
			while (j < pattern.length() && match) {
				
				if (pattern.charAt(j) != text.charAt(i + j))
					match = false;
				else
					j++;
			}
			
			if (match)
				return i;
			else {
				
				if (i == lastAlign)
					return -1;
				
				char c = text.charAt(i + pattern.length());
				
				i += shift(c);
			}
			
		} while (i <= lastAlign);
		
		return -1;
	}
}

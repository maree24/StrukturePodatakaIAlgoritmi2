
public class BruteForce {
	
	public static int search(String pattern, String text) {
		
		if (pattern.length() > text.length())
			throw new IllegalArgumentException("pattern duzi od teksta");
		
		for (int i = 0; i <= text.length() - pattern.length(); i++) {
			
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
		}
		
		return -1;
	}
}

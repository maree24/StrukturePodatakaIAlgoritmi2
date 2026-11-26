
public class RK {
	
	private static final int LP = 15485863;
	private String pattern, text;
	private int hP, hT;
	private int fcFactor; // 31^L % LP
	
	public RK(String pattern, String text) {
		
		if (pattern.length() > text.length())
			throw new IllegalArgumentException("pattern duzi od teksta");
		
		this.pattern = pattern;
		this.text = text;
		
		this.hP = computeHash(pattern, pattern.length());
		this.hT = computeHash(text, pattern.length());
		
		fcFactor = 1;
		
		for (int i = 0; i < pattern.length() - 1; i++) {
			
			fcFactor = (fcFactor * 31) % LP;
		}
	}

	private int computeHash(String string, int length) {
		
		int hash = 0;
		
		for (int i = 0; i < length; i++) {
			
			hash = ((31 * hash) % LP + string.charAt(i)) % LP;
		}
		
		return hash;
	}
	
	private void updateHash(int pos) {
		
		hT = (hT + LP - (text.charAt(pos) * fcFactor) % LP) % LP;
		hT = ((31 * hT) % LP + text.charAt(pos + pattern.length())) % LP;
	}
	
	public int search() {
		
		int lastAlign = text.length() - pattern.length();
		
		for (int i = 0; i <= lastAlign; i++) {
			
			if (hP == hT) {
				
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
			
			if (i < lastAlign)
				updateHash(i);
		}
		
		return -1;
	}
}

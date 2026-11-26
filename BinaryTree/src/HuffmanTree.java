import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class HuffmanTree {
	
	private class CharFrequency implements Comparable<CharFrequency> {
		
		char c;
		int frequency;
		
		public CharFrequency(char c, int frequency) {
			
			this.c = c;
			this.frequency = frequency;
		}
		
		public int compareTo(CharFrequency other) {
			
			return this.frequency - other.frequency;
		}
		
		public String toString() {
			return "[" + c + ", f = " + frequency + "]";
			}
	}
	
	private LinkedList<CharFrequency> frequencyList;
	
	private BinaryTree<CharFrequency> huffmanTree;
	
	
	public HuffmanTree(String inputText) {
		
		computeFrequencies(inputText);
		construct();
	}

	private void computeFrequencies(String inputText) {
		
		frequencyList = new LinkedList<>();
		HashMap<Character, CharFrequency> frequencyIndex = new HashMap<>();
		
		for (int i = 0; i < inputText.length(); i++) {
			
			char c = inputText.charAt(i);
			
			CharFrequency cf = frequencyIndex.get(c);
			
			if (cf == null) {
				
				cf = new CharFrequency(c, 1);
				frequencyIndex.put(c, cf);
				frequencyList.addLast(cf);
			}
			
			cf.frequency++;
		}
	}

	private void construct() {
		
		int numCharacters = frequencyList.size();
		
		PriorityQueue<BTNode<CharFrequency>> pq = new PriorityQueue<>(numCharacters);
		
		Iterator<CharFrequency> it = frequencyList.iterator();
		
		while (it.hasNext()) {
			
			CharFrequency cf = it.next();
			BTNode<CharFrequency> node = new BTNode<CharFrequency>(cf);
			pq.add(node);
		}
		
		while (pq.size() >= 2) {
			
			BTNode<CharFrequency> rightSubTree = pq.poll();
			int rightFreq = rightSubTree.getInfo().frequency;
			
			BTNode<CharFrequency> leftSubTree = pq.poll();
			int leftFreq = leftSubTree.getInfo().frequency;
			
			int agregFrequency = rightFreq + leftFreq;
			CharFrequency cf = new CharFrequency('#', agregFrequency);
			BTNode<CharFrequency> node = new BTNode<CharFrequency>(cf);
			
			
			node.setRight(rightSubTree);
			node.setLeft(leftSubTree);
			
			pq.add(node);
		}
		
		huffmanTree = new BinaryTree<>();
		huffmanTree.setRoot(pq.poll());
	}
	
	public void printCodes() {
		
		BTNode<CharFrequency> root = huffmanTree.getRoot();
		
		if (root.getLeft() == null || root.getRight() == null) {
			
			System.out.println(root.getInfo() + "---> 1");
		}
		else {
			printCodes(root, "");
		}
			
	}

	private void printCodes(BTNode<CharFrequency> current, String code) {
		
		if (current.getLeft() == null || current.getRight() == null) {
			
			System.out.println(current.getInfo() + " --> " + code);
		}
		else {
			
			BTNode<CharFrequency> left = current.getLeft();
			
			if (left != null) {
				
				printCodes(left, code + "0");
			}
			
			BTNode<CharFrequency> right = current.getRight();
			
			if (right != null) {
				
				printCodes(right, code + "1");
			}
		}
	}
	
}


public class BST<T extends Comparable<T>> implements Set<T> {
	
	BTNode<T> root;
	
	public BST() {
		this.root = null;
	}
	
	public BST(BTNode<T> root) {
		this.root = root;
	}
	
	private class SearchResult {
		
		BTNode<T> parent, node;
		
		public SearchResult(BTNode<T> parent, BTNode<T> node) {
			this.parent = parent;
			this.node = node;
		}
	}
	
	private SearchResult search(T element) {
		
		BTNode<T> current = root, parent = null;
		boolean found = false;
		
		while (current != null && !found) {
			
			int cmp = current.getInfo().compareTo(element);

			if (cmp == 0)
				found = true;
			else {
				
				parent = current;
				
				if (cmp > 0)
					current = current.getLeft();
				else
					current = current.getRight();
			}
		}
		
		return new SearchResult(parent, current);
	}
	
	public boolean member(T element) {
		
		SearchResult sr = search(element);
		
		return sr.node != null;
	}
	
	public boolean insert(T element) {
		
		if (root == null) {
			
			root = new BTNode<T>(element);
			return true;
		}
		
		SearchResult sr = search(element);
		
		if (sr.node != null)
			return false;
		
		BTNode<T> node = new BTNode<T>(element);
		
		if (node.getInfo().compareTo(sr.parent.getInfo()) > 0) {
			
			sr.parent.setRight(node);
		}
		else
			sr.parent.setLeft(node);
		
		return true;
	}
	
	public boolean remove(T element) {
		
		SearchResult sr = search(element);
		
		BTNode<T> toRemove = sr.node, parent = sr.parent;
		
		if (toRemove.getLeft() == null && toRemove.getRight() == null) {
			
			removeLeaf(toRemove, parent);
		}
		else if (toRemove.getLeft() == null || toRemove.getRight() == null) {
			
			removeInternalWithOneChild(toRemove, parent);
		}
		else
			removeInternal(toRemove, parent);
		
		return true;
	}

	private void removeLeaf(BTNode<T> toRemove, BTNode<T> parent) {
		
		if (toRemove == root)
			root = null;
		else {
			
			boolean left = parent.getLeft() == toRemove;
			
			if (left) {
				
				parent.setLeft(null);
			}
			else
				parent.setRight(null);
		}
	}
	
	
	private void removeInternalWithOneChild(BTNode<T> toRemove, BTNode<T> parent) {
		
		BTNode<T> toRemoveChild = toRemove.getLeft();
		
		if (toRemoveChild != null)
			toRemoveChild = toRemove.getLeft();
		else
			toRemoveChild = toRemove.getRight();
		
		if (parent == null) {
			
			root = toRemoveChild;
		}
		else {
			
			boolean left = parent.getLeft() == toRemove;
			
			if (left)
				parent.setLeft(toRemoveChild);
			else
				parent.setRight(toRemoveChild);
		}
	}
	
	private void removeInternal(BTNode<T> toRemove, BTNode<T> parent) {
		
		BTNode<T> min = toRemove.getRight(), minParent = toRemove;
		
		while (min.getLeft() != null) {
			minParent = min;
			min = min.getLeft();
		}
		
		T info = min.getInfo();
		
		if (minParent == toRemove) {
			
			minParent.setRight(min.getRight());
		}
		else
			minParent.setLeft(min.getRight());
		
		toRemove.setInfo(info);
 	}
	
}

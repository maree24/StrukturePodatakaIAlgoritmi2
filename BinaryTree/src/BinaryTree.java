import java.util.ArrayList;
import java.util.Stack;

public class BinaryTree<T extends Comparable<T>> {
	
	private BTNode<T> root;
	
	public boolean isEmpty() {
		
		return root == null;
	}
	
	public void setRoot(BTNode<T> root) {
		
		this.root = root;
	}
	
	public BTNode<T> getRoot() {
		return root;
	}
	
	public int getSize() {
		
		if (root == null)
			return 0;
		
		return getSize(root);
	}

	private int getSize(BTNode<T> current) {
		
		int leftSize = 0;
		
		BTNode<T> left = current.getLeft();
		
		if (left != null) {
			
			leftSize = getSize(left);
		}
		
		int rightSize = 0;
		
		BTNode<T> right = current.getRight();
		
		if (right != null) {
			
			rightSize = getSize(right);
		}
		
		return 1 + leftSize + rightSize;
	}
	
	public int getDepth() {
		
		if (root == null)
			return -1;
		
		return getDept(root);
	}

	private int getDept(BTNode<T> current) {
		
		int leftSize = -1;
		
		BTNode<T> left = current.getLeft();
		
		if (left != null) {
			
			leftSize = getDept(left);
		}
		
		int rightSize = -1;
		
		BTNode<T> right = current.getRight();
		
		if (right != null) {
			
			rightSize = getDept(right);
		}
		
		if (leftSize > rightSize)
			return 1 + leftSize;
		else
			return 1 + rightSize;
	}
	
	public BTNode<T> dfs(T info) {
		
		if (root != null) {
			
			return dfs(root, info);
		}
		
		return null;
	}

	private BTNode<T> dfs(BTNode<T> current, T info) {
		
		if (current.getInfo().equals(info))
			return current;
		
		BTNode<T> left = current.getLeft();
		
		if (left != null) {
			
			BTNode<T> l = dfs(left, info);
			
			if (l != null)
				return l;
		}
		
		BTNode<T> right = current.getRight();
		
		if (right != null) {
			
			BTNode<T> r = dfs(right, info);
			
			if (r != null)
				return r;
		}
		
		return null;
	}
	
	public BTNode<T> bfs(T info) {
		
		if (root != null)
			return bfs(root, info);
		
		return null;
	}
	

	private BTNode<T> bfs(BTNode<T> current, T info) {
		
		ArrayList<BTNode<T>> queue = new ArrayList<>();
		
		queue.add(current);
		
		while (!queue.isEmpty()) {
			
			BTNode<T> f = queue.removeFirst();
			
			if (f.getInfo().equals(info))
				return f;
			
			if (f.getLeft() != null)
				queue.addLast(f.getLeft());
			
			if (f.getRight() != null)
				queue.addLast(f.getRight());
		}
		
		return null;
	}
	
	
	public BTNode<T> dfsIter(T info) {
		
		if (root != null)
			return dfsIter(root, info);
		
		return null;
	}
	
	private BTNode<T> dfsIter(BTNode<T> current, T info) {
		
		Stack<BTNode<T>> stack = new Stack<>();
		
		stack.push(current);
		
		while (!stack.isEmpty()) {
			
			BTNode<T> f = stack.pop();
			
			if (f.getInfo().equals(info))
				return f;
			
			if (f.getRight() != null) {
				
				stack.push(f.getRight());
			}
			
			if (f.getLeft() != null) {
				
				stack.push(f.getLeft());
			}
		}
		
		return null;
	}

	public void preOrder() {
		preOrder(root);
	}
	
	private void preOrder(BTNode<T> current) {
		
		if (current != null) {
			
			System.out.println(current.getInfo());
			preOrder(current.getLeft());
			preOrder(current.getRight());
		}
		
	}

	public void inOrder() {
		inOrder(root);
	}
	
	private void inOrder(BTNode<T> current) {

		if (current != null) {
			
			preOrder(current.getLeft());
			System.out.println(current.getInfo());
			preOrder(current.getRight());
		}
		
	}

	public void postOrder() {
		postOrder(root);
	}

	private void postOrder(BTNode<T> current) {

		if (current != null) {
			
			preOrder(current.getLeft());
			preOrder(current.getRight());
			System.out.println(current.getInfo());
		}
		
	}
}

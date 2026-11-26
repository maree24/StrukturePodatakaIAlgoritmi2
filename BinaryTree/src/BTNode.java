
public class BTNode<T extends Comparable<T>> implements Comparable<BTNode<T>>{

	private T info;
	private BTNode<T> left, right;
	
	public BTNode(T info, BTNode left, BTNode right) {
		
		this.info = info;
		this.left = left;
		this.right = right;
	}
	
	public BTNode(T info) {
		this.info = info;
	}

	public T getInfo() {
		return info;
	}

	public void setInfo(T info) {
		this.info = info;
	}

	public BTNode<T> getLeft() {
		return left;
	}

	public void setLeft(BTNode<T> left) {
		this.left = left;
	}

	public BTNode<T> getRight() {
		return right;
	}

	public void setRight(BTNode<T> right) {
		this.right = right;
	}
	
	public int compareTo(BTNode<T> other) {
		
		return this.info.compareTo(other.info);
	}
}

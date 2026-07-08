package adt.bst;

import java.util.List;

import adt.bt.BTNode;

public class BSTImpl<T extends Comparable<T>> implements BST<T> {

	protected BSTNode<T> root;

	public BSTImpl() {
		root = new BSTNode<T>();
	}

	public BSTNode<T> getRoot() {
		return this.root;
	}

	@Override
	public boolean isEmpty() {
		return root.isEmpty();
	}

	@Override
	public int height() {
		return this.height(this.root);
	}

	private int height(BTSNode<T> node) {
		int r = -1;
		if (!node.isEmpty()) {
			r = 1 + Math.max(height((BSTNode<T>) node.getLeft()), height((BSTNode<T>) node.getRight()));
		}
		return r;
	}

	@Override
	public BSTNode<T> search(T element) {
		return this.search(this.root, element);
	}

	private BSTNode<T> search(BTNode<T> node, T element) {
		BSTNode<T> ans = node;

		if (!node.isEmpty() && element != null) {
			if (node.getData().compareTo(element) > 0) {
				ans = search((BSTNode<T>) node.getLeft(), element);
			} else if (node.getData().compareTo(element) < 0) {
				ans = search((BSTNode<T>) node.getRight(), element);
			}
		}
		return ans;
	}

	@Override
	public void insert(T element) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Not implemented yet!");
	}

	@Override
	public BSTNode<T> maximum() {
		BSTNode<T> maximum = null;
		if (!this.isEmpty()) {
			maximum = this.maximum(this.root);
		}
		return maximum;
	}

	private BSTNode<T> maximum(BSTNode<T> node) {
		while (!node.getRight().isEmpty()) {
			node = (BSTNode<T>) node.getRight();
		}
		return node;
	}

	@Override
	public BSTNode<T> minimum() {
		BSTNode<T> minimum = null;
		if (!this.isEmpty()) {
			minimum = this.minimum(this.root);
		}
		return minimum;
	}

	private BSTNode<T> minimum(BSTNode<T> node) {
		while (!node.getLeft().isEmpty()) {
			node = (BSTNode<T>) node.getLeft();
		}
		return node;
	}

	@Override
	public BSTNode<T> sucessor(T element) {
		BSTNode<T> elementNode = search(element);
		BSTNode<T> sucessor = null;

		if(element != null) {
			if(!elementNode.getRight().isEmpty()) {
				sucessor = minimum((BSTNode<T>)elementNode);
			} else{
				BSTNode<T> parentElementNode = (BSTNode) elementNode.getParent();
				while(parentElementNode != null && elementNode.equals(parentElementNode)) {
					elementNode = parentElementNode;
					parentElementNode = (BSTNode<T>) parentElementNode.getParent();
				}
				sucessor = parentElementNode;
			}
		}
		return sucessor
	}

	@Override
	public BSTNode<T> predecessor(T element) {
		BSTNode<T> elementNode = search(element);
		BSTNode<T> predecessor = null;

		if (element != null) {

		}
	}

	@Override
	public void remove(T element) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Not implemented yet!");
	}

	@Override
	public List<T> preOrder() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Not implemented yet!");
	}

	@Override
	public List<T> order() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Not implemented yet!");
	}

	@Override
	public List<T> postOrder() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Not implemented yet!");
	}

	/**
	 * Método já implementado com recursão. Entenda como funciona e use uma idéia
	 * similar para implementar os outros.
	 */
	@Override
	public int size() {
		return size(root);
	}

	private int size(BSTNode<T> node) {
		int result = 0;
		// caso base significa fazer nada (return 0)
		if (!node.isEmpty()) { // caso indutivo
			result = 1 + size((BSTNode<T>) node.getLeft())
					+ size((BSTNode<T>) node.getRight());
		}
		return result;
	}

}

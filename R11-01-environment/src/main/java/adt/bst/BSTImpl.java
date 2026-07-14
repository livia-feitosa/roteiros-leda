package adt.bst;

import java.util.List;
import java.util.ArrayList;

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

	private int height(BSTNode<T> node) {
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

	private BSTNode<T> search(BSTNode<T> node, T element) {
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
		if(element != null) {
			this.insert(this.root, element);
		}
	}

	private void insert(BSTNode<T> node, T element) {
		if(node.isEmpty()) {
			node.setData(element);
			BSTNode<T> leftNil = new BSTNode<>();
			leftNil.setParent(node);
			node.setLeft(leftNil);
			BSTNode<T> rightNil = new BSTNode<>();
			rightNil.setParent(node);
			node.setRight(rightNil);
		} else {
            if (element.compareTo(node.getData()) < 0) {
                insert((BSTNode<T>) node.getLeft(), element);
            } else if (element.compareTo(node.getData()) > 0) {
                insert((BSTNode<T>) node.getRight(), element);
            }
        }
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

		if(element != null && !elementNode.isEmpty()) {
			if (!elementNode.getRight().isEmpty()) {
                sucessor = minimum((BSTNode<T>) elementNode.getRight());
            } else {
				BSTNode<T> parentElementNode = (BSTNode) elementNode.getParent();
				while (parentElementNode != null && !parentElementNode.isEmpty() && elementNode.equals(parentElementNode.getRight())) {
                    elementNode = parentElementNode;
                    parentElementNode = (BSTNode<T>) parentElementNode.getParent();
                }
				sucessor = parentElementNode;
			}
		}
		return sucessor;
	}

	@Override
	public BSTNode<T> predecessor(T element) {
		BSTNode<T> elementNode = search(element);
		BSTNode<T> predecessor = null;

		if(element != null && !elementNode.isEmpty()) {
			if (!elementNode.getLeft().isEmpty()) {
				predecessor = maximum((BSTNode<T>) elementNode.getLeft());
			} else {
				BSTNode<T> parentElementNode = (BSTNode) elementNode.getParent();
				while (parentElementNode != null && !parentElementNode.isEmpty() && elementNode.equals(parentElementNode.getLeft())) {
					elementNode = parentElementNode;
					parentElementNode = (BSTNode<T>) parentElementNode.getParent();
				}
				predecessor = parentElementNode;
			}
		}
		return predecessor;
    }

	@Override
	public void remove(T element) {
		BSTNode<T> node = search(element);
		if(element != null && !node.isEmpty()) {
			this.remove(node);
		}
	}

	private void remove(BSTNode<T> node) {
		if(node.getLeft().isEmpty() && node.getRight().isEmpty()) {
			node.setData(null);
			node.setLeft(null);
			node.setRight(null);
		} else if(node.getLeft().isEmpty()) {
			if(node.equals(this.root)) {
				this.root = (BSTNode<T>) node.getRight();
				this.root.setParent(null);
			} else {
				BSTNode<T> parent = (BSTNode<T>) node.getParent();
				if(node.equals(parent.getLeft())) {
					parent.setLeft(node.getRight());
				} else {
					parent.setRight(node.getRight());
				}
				node.getRight().setParent(parent);
			}
		} else if(node.getRight().isEmpty()) {
			if(node.equals(this.root)) {
				this.root = (BSTNode<T>) node.getLeft();
				this.root.setParent(null);
			} else {
				BSTNode<T> parent = (BSTNode<T>) node.getParent();
				if(node.equals(parent.getLeft())) {
					parent.setLeft(node.getLeft());
				} else {
					parent.setRight(node.getLeft());
				}
				node.getLeft().setParent(parent);
			}
		} else {
			BSTNode<T> sucessor = (BSTNode<T>) sucessor(node.getData());
			node.setData(sucessor.getData());
			remove(sucessor);
		}
	}

	@Override
	public List<T> preOrder() {
		List<T> result = new ArrayList<>();
		this.preOrder(this.root, result);
		return result;
	}

	private void preOrder(BSTNode<T> node, List<T> result) {
		if (!node.isEmpty()) {
			result.add(node.getData());
			preOrder((BSTNode<T>) node.getLeft(), result);
			preOrder((BSTNode<T>) node.getRight(), result);
		}
	}

	@Override
	public List<T> order() {
		List<T> result = new ArrayList<>();
		this.order(this.root, result);
		return result;
	}

	private void order(BSTNode<T> node, List<T> result) {
		if (!node.isEmpty()) {
			order((BSTNode<T>) node.getLeft(), result);
			result.add(node.getData());
			order((BSTNode<T>) node.getRight(), result);
		}
	}

	@Override
	public List<T> postOrder() {
		List<T> result = new ArrayList<>();
		this.postOrder(this.root, result);
		return result;
	}

	private void postOrder(BSTNode<T> node, List<T> result) {
		if (!node.isEmpty()) {
			postOrder((BSTNode<T>) node.getLeft(), result);
			postOrder((BSTNode<T>) node.getRight(), result);
			result.add(node.getData());
		}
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

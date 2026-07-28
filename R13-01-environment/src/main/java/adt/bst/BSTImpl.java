package adt.bst;

import java.util.ArrayList;
import java.util.List;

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
        if(!node.isEmpty()) {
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

        if(!node.isEmpty() && element != null) {
            if(node.getData().compareTo(element ) > 0) {
                ans = search((BSTNode<T>) node.getLeft(), element);
            } else if (node.getData().compareTo(element) < 0) {
                ans = search((BSTNode<T>) node.getRight(), element);
            }
        }
        return ans;
    }
	
	@Override
	public void insert(T element) {
		if (element != null) {
			this.insert(this.root, element);
		}
	}
	
	private void insert(BSTNode<T> node, T element) {
		if (node.isEmpty()) {
			node.setData(element);

			BSTNode<T> leftNode = new BSTNode<T>();
			BSTNode<T> rightNode = new BSTNode<T>();

			leftNode.setParent(node);
			rightNode.setParent(node);

			node.setLeft(leftNode);
			node.setRight(rightNode);
		} else {
			if (element.compareTo(node.getData()) < 0) {
				this.insert((BSTNode<T>) node.getLeft(), element);
			} else if (element.compareTo(node.getData()) > 0) {
				this.insert((BSTNode<T>) node.getRight(), element);
			}
		}
	}

	@Override
	public BSTNode<T> maximum() {
		BSTNode<T> maximum = null;
		if(!this.isEmpty()) {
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
		BSTNode<T> successor = null;

		if (element != null && !elementNode.isEmpty()) {
			if (!elementNode.getRight().isEmpty()) {
				successor = minimum((BSTNode<T>) elementNode.getRight());
			} else {
				BSTNode<T> parentElementNode = (BSTNode<T>) elementNode.getParent();
				while (parentElementNode != null && elementNode.equals(parentElementNode.getRight())) {
					elementNode = parentElementNode;
					parentElementNode = (BSTNode<T>) parentElementNode.getParent();
				}
				successor = parentElementNode;
			}
		}
		return successor;	
	}

	@Override
	public BSTNode<T> predecessor(T element) {
		BSTNode<T> elementNode = search(element);
		BSTNode<T> predecessor = null;

		if (element != null && !elementNode.isEmpty()) {
			if (!elementNode.getLeft().isEmpty()) {
				predecessor = maximum((BSTNode<T>) elementNode.getLeft());
			} else {
				BSTNode<T> parentElementNode = (BSTNode<T>) elementNode.getParent();
				while (parentElementNode != null && elementNode.equals(parentElementNode.getLeft())) {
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

		if (element != null && !node.isEmpty()) {
			if (node.isLeaf()) {
				node.setData(null);
				node.setLeft(null);
				node.setRight(null);
			} else if ((!node.getLeft().isEmpty() && node.getRight().isEmpty())
					|| (node.getLeft().isEmpty() && !node.getRight().isEmpty())) {
				if (!node.equals(this.root)) {
					if(node.getParent().getLeft().equals(node)) {
						if (node.getLeft().isEmpty()) {
							node.getParent().setLeft(node.getRight());
							node.getRight().setParent(node.getParent());
						} else {
							node.getParent().setLeft(node.getLeft());
							node.getLeft().setParent(node.getParent());
						}
					} else {
						if (node.getLeft().isEmpty()) {
							node.getParent().setRight(node.getLeft());
							node.getLeft().setParent(node.getParent());
						} else {
							node.getParent().setRight(node.getRight());
							node.getRight().setParent(node.getParent());
						}
					}
				} else {
					if(!node.getLeft().isEmpty()) {
						node.getLeft().setParent(null);
						this.root = (BSTNode<T>) node.getLeft();
					} else {
						node.getRight().setParent(null);
						this.root = (BSTNode<T>) node.getRight();
					}
				}
			} else {
				T successor = sucessor(node.getData()).getData();
				remove(successor);
				node.setData(successor);
			}
		}
	}

	@Override
	public List<T> preOrder() {
		List<T> list = new ArrayList<T>();
		preOrder(this.root, list);
		return list;	
	}

	private void preOrder(BSTNode<T> node, List<T> list){
		if(!node.isEmpty()){
			list.add(node.getData());
			preOrder((BSTNode<T>) node.getLeft(), list);
			preOrder((BSTNode<T>) node.getRight(), list);
		}
	}

	@Override
	public List<T> order() {
		List<T> list = new ArrayList<T>();
		order(this.root, list);
		return list;	
	}

	private void order(BSTNode<T> node, List<T> list){
		if(!node.isEmpty()){
			order((BSTNode<T>) node.getLeft(), list);
			list.add(node.getData());
			order((BSTNode<T>) node.getRight(), list);
		}
	}

	@Override
	public List<T> postOrder() {
		List<T> list = new ArrayList<T>();
		postOrder(this.root, list);
		return list;	
	}

	private void postOrder(BSTNode<T> node, List<T> list){
		if(!node.isEmpty()){
			postOrder((BSTNode<T>) node.getLeft(), list);
			postOrder((BSTNode<T>) node.getRight(), list);
			list.add(node.getData());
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
 
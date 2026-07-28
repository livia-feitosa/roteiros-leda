package adt.avltree;

import adt.bst.BSTImpl;
import adt.bst.BSTNode;
import adt.bt.Util;

/**
 * 
 * Implementacao de uma arvore AVL
 * A CLASSE AVLTree herda de BSTImpl. VOCE PRECISA SOBRESCREVER A IMPLEMENTACAO
 * DE BSTIMPL RECEBIDA COM SUA IMPLEMENTACAO "OU ENTAO" IMPLEMENTAR OS SEGUITNES
 * METODOS QUE SERAO TESTADOS NA CLASSE AVLTREE:
 *  - insert
 *  - preOrder
 *  - postOrder
 *  - remove
 *  - height
 *  - size
 *
 * @author Claudio Campelo
 *
 * @param <T>
 */
public class AVLTreeImpl<T extends Comparable<T>> extends BSTImpl<T> implements
		AVLTree<T> {

	@Override
	public void insert(T element) {
		super.insert(element);
		BSTNode<T> node = search(element);
		rebalanceUp(node);
	}

	@Override
	public void remove(T element) {
		BSTNode<T> node = search(element);

		if (node != null && !node.isEmpty()) {
			remove(node);
		}
	}

	private void remove(BSTNode<T> node) {
		BSTNode<T> parentToRebalance = (BSTNode<T>) node.getParent();

        if (node.isLeaf()) {
            node.setData(null);
            node.setLeft(null);
            node.setRight(null);
            rebalanceUp(parentToRebalance);

        } else if (!node.getLeft().isEmpty() && !node.getRight().isEmpty()) {
            BSTNode<T> sucessor = sucessor(node.getData());
            T sucessorData = sucessor.getData();

            remove(sucessor); 
            node.setData(sucessorData);

		} else {
			BSTNode<T> child;
            if (node.getLeft().isEmpty()) {
                child = (BSTNode<T>) node.getRight();
            } else {
                child = (BSTNode<T>) node.getLeft();
            }

            if (parentToRebalance != null) {
                if (parentToRebalance.getLeft().equals(node)) {
                    parentToRebalance.setLeft(child);
                } else {
                    parentToRebalance.setRight(child);
                }
                child.setParent(parentToRebalance);
            } else {
                this.root = child;
                this.root.setParent(null);
            }
            rebalanceUp(parentToRebalance);
		}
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


	// AUXILIARY
	protected int calculateBalance(BSTNode<T> node) {
		int ans = 0;
		if(!node.isEmpty()) {
			ans = this.height((BSTNode<T>) node.getLeft()) - this.height((BSTNode<T>) node.getRight());
		}
		return ans;
	}

	// AUXILIARY
	protected void rebalance(BSTNode<T> node) {
		if(node != null && !node.isEmpty()) {
			int balance = calculateBalance(node);

			BSTNode<T> left = (BSTNode<T>) node.getLeft();
			BSTNode<T> right = (BSTNode<T>) node.getRight();
			BSTNode<T> newRoot = null;

			if (balance > 1) {
				int leftBalance = calculateBalance(left);

				if(leftBalance >= 0) {
                    newRoot = Util.rightRotation(node);
                } else {
                    Util.leftRotation(left);
                    newRoot = Util.rightRotation(node);
                }

			} else if(balance < -1) {
				int rightBalance = calculateBalance(right);

				if(rightBalance <= 0) {
                    newRoot = Util.leftRotation(node);
                } else {
                    Util.rightRotation(right);
                    newRoot = Util.leftRotation(node);
                }
			}

			if (newRoot != null) {
				if(node.equals(this.root)) {
					this.root = newRoot;
				}
			}
		}
	}

	// AUXILIARY
	protected void rebalanceUp(BSTNode<T> node) {
		if (node != null && !node.isEmpty()) {
			rebalance(node);
			rebalanceUp((BSTNode<T>) node.getParent());
		}
	}
}

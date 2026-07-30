package adt.problems;

import adt.bt.*;;

public class isABC<T extends Comparable<T>> {

    protected BTNode<T> root;

    public boolean isABC() {
        boolean result = false;
        if(this.root != null && !this.root.isEmpty()) {
            int height = height(this.root);
            int leaves = countLeaves(this.root);

            result = leaves == Math.pow(2, height);
        }

        return result;
    }

    public int countLeaves() {
        return countLeaves(this.root);
    }

    public int countLeaves(BTNode<T> node) {
        int result = 0;
        if(node != null &&!node.isEmpty()) {
            if(node.isLeaf()) {
                result = 1;
            } else {
                result = countLeaves(node.getLeft()) + countLeaves(node.getRight());
            }
        }
        return result;
    }

    public int height() {
		return this.height(this.root);
	}

	private int height(BTNode<T> node) {
		int r = -1;
		if (node != null && !node.isEmpty() && node.getData() != null) {
			r = 1 + Math.max(height(node.getLeft()), height(node.getRight()));
		}
		return r;
	}
}

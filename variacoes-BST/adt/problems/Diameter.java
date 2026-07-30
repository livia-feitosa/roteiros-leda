package adt.problems;

import adt.bst.BSTNode;
import adt.bt.BTNode;

public class Diameter<T extends Comparable<T>> {
    private int max;
    private BTNode<T> root;

    public int diameter() {
        recursiveDiameter(this.root);
        return this.max;
    }

    private int recursiveDiameter(BTNode<T> node) {
        int result = 0;
        if(!node.isEmpty()) {
            int left = recursiveDiameter((BSTNode<T>)node.getLeft());
            int right = recursiveDiameter((BSTNode<T>) node.getRight());
            max = Math.max(left + right, max);
            result = Math.max(left, right) + 1;
        }
        return result;
    }
    
}

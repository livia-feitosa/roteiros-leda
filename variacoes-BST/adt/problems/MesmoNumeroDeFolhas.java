package adt.problems;

import adt.bst.BSTNode;
import adt.bt.BTNode;

public class MesmoNumeroDeFolhas<T extends Comparable<T>> {
    
    public boolean mesmoNumDeFolhas(BSTNode<T> bst1, BSTNode<T> bst2) {
        return countLeaves(bst1) == countLeaves(bst2);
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
}

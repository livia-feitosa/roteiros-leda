package adt.problems;

import adt.bst.BSTNode;
import adt.bt.BTNode;

public class IsIsomorphic<T extends Comparable<T>> {
    
    public boolean isIsomorphic(BSTNode<T> bst1, BSTNode<T> bst2) {
        return isSimilar(bst1, bst2);
    }

    public boolean isSimilar(BTNode<T> node1, BTNode<T> node2){
        boolean r = false;

        if(node1.isEmpty() && node2.isEmpty()) {
            r = true;
        } else if(node1.isEmpty() || node2.isEmpty()) {
            r = false;
        } else {
            r = isSimilar(node1.getLeft(), node2.getLeft()) && isSimilar(node1.getRight(), node2.getRight());
        }
        return r;
    }
}

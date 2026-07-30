package adt.problems;

import adt.bst.BSTNode;

public class IsFullBST<T extends Comparable<T>> {
 
    public boolean isFull(BSTNode<T> node) {
        boolean ans = true;
        if(!node.isEmpty()) {
            if(node.getLeft().isEmpty() && node.getRight().isEmpty()) {
                ans = true;
            } else if(node.getLeft().isEmpty() || node.getRight().isEmpty()) {
                ans = false;
            } else {
                ans = isFull((BSTNode<T>) node.getLeft()) && isFull((BSTNode<T>) node.getRight());
            }
        }
        return ans;
    } 
}
